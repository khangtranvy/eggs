package com.example.eggs.service;

import com.example.eggs.dto.AuthResponse;
import com.example.eggs.dto.FarmDto;
import com.example.eggs.dto.LoginRequest;
import com.example.eggs.dto.NguoiDungDto;
import com.example.eggs.dto.NguoiDungFarmRoleRequest;
import com.example.eggs.dto.NguoiDungRequest;
import com.example.eggs.dto.RoleDto;
import com.example.eggs.entity.NguoiDung;
import com.example.eggs.entity.NguoiDungTraiGa;
import com.example.eggs.entity.TraiGa;
import com.example.eggs.entity.VaiTro;
import com.example.eggs.repository.NguoiDungRepository;
import com.example.eggs.repository.NguoiDungTraiGaRepository;
import com.example.eggs.repository.TraiGaRepository;
import com.example.eggs.repository.VaiTroRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Set;
import java.util.stream.Collectors;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class NguoiDungService implements UserDetailsService {

    private final NguoiDungRepository nguoiDungRepository;
    private final NguoiDungTraiGaRepository nguoiDungTraiGaRepository;
    private final TraiGaRepository traiGaRepository;
    private final VaiTroRepository vaiTroRepository;
    private final PasswordEncoder passwordEncoder;

    public NguoiDungService(NguoiDungRepository nguoiDungRepository,
                            NguoiDungTraiGaRepository nguoiDungTraiGaRepository,
                            TraiGaRepository traiGaRepository,
                            VaiTroRepository vaiTroRepository,
                            PasswordEncoder passwordEncoder) {
        this.nguoiDungRepository = nguoiDungRepository;
        this.nguoiDungTraiGaRepository = nguoiDungTraiGaRepository;
        this.traiGaRepository = traiGaRepository;
        this.vaiTroRepository = vaiTroRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        NguoiDung nguoiDung = nguoiDungRepository.findByTenDangNhap(username)
                .orElseThrow(() -> new UsernameNotFoundException("Người dùng không tồn tại: " + username));

        Set<GrantedAuthority> authorities = nguoiDung.getRoles().stream()
                .map(nguoiDungTraiGa -> new SimpleGrantedAuthority("ROLE_" + normalizeRoleName(nguoiDungTraiGa.getVaiTro().getTenVaiTro())))
                .collect(Collectors.toSet());

        return User.withUsername(nguoiDung.getTenDangNhap())
                .password(nguoiDung.getMatKhau())
                .authorities(authorities)
                .accountExpired(false)
                .accountLocked(false)
                .credentialsExpired(false)
                .disabled(false)
                .build();
    }

    @Transactional(readOnly = true)
    public AuthResponse authenticate(LoginRequest request) {
        NguoiDung nguoiDung = nguoiDungRepository.findByTenDangNhap(request.getUsername())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Tên đăng nhập hoặc mật khẩu không đúng"));

        boolean validPassword = passwordEncoder.matches(request.getPassword(), nguoiDung.getMatKhau());
        if (!validPassword && !request.getPassword().equals(nguoiDung.getMatKhau())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Tên đăng nhập hoặc mật khẩu không đúng");
        }

        Set<RoleDto> roles = nguoiDung.getRoles().stream()
                .map(nguoiDungTraiGa -> new RoleDto(
                        nguoiDungTraiGa.getVaiTro().getId(),
                        nguoiDungTraiGa.getVaiTro().getTenVaiTro()))
                .collect(Collectors.toSet());

        List<FarmDto> farms = nguoiDung.getRoles().stream()
                .collect(Collectors.collectingAndThen(
                        Collectors.toMap(
                                relation -> relation.getTraiGa().getId() + ":" + relation.getVaiTro().getId(),
                                this::buildFarmDto,
                                (existing, replacement) -> existing,
                                java.util.LinkedHashMap::new
                        ),
                        map -> java.util.List.copyOf(map.values())
                ));

        return new AuthResponse(
                nguoiDung.getId(),
                nguoiDung.getTenDangNhap(),
                nguoiDung.getHoTen(),
                nguoiDung.getSoDienThoai(),
                nguoiDung.getNgayTao(),
                roles,
                farms
        );
    }

    @Transactional(readOnly = true)
    public Page<NguoiDungDto> list(String search, Pageable pageable) {
        Page<NguoiDung> page = (search == null || search.isBlank())
                ? nguoiDungRepository.findAll(pageable)
                : nguoiDungRepository.findByTenDangNhapContainingIgnoreCaseOrHoTenContainingIgnoreCase(search, search, pageable);
        return page.map(this::toDto);
    }

    @Transactional(readOnly = true)
    public NguoiDungDto getById(Long id) {
        NguoiDung nguoiDung = nguoiDungRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Người dùng không tồn tại"));
        return toDto(nguoiDung);
    }

    @Transactional
    public NguoiDungDto create(NguoiDungRequest request) {
        if (request.getMatKhau() == null || request.getMatKhau().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Mật khẩu không được để trống");
        }
        nguoiDungRepository.findByTenDangNhap(request.getTenDangNhap().trim()).ifPresent(existing -> {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Tên đăng nhập đã tồn tại");
        });

        NguoiDung nguoiDung = new NguoiDung();
        nguoiDung.setTenDangNhap(request.getTenDangNhap().trim());
        nguoiDung.setMatKhau(passwordEncoder.encode(request.getMatKhau()));
        nguoiDung.setHoTen(request.getHoTen());
        nguoiDung.setSoDienThoai(request.getSoDienThoai());
        nguoiDung.getRoles().clear();
        syncRoles(nguoiDung, request.getFarmRoles());

        return toDto(nguoiDungRepository.save(nguoiDung));
    }

    @Transactional
    public NguoiDungDto update(Long id, NguoiDungRequest request) {
        NguoiDung nguoiDung = nguoiDungRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Người dùng không tồn tại"));

        if (!nguoiDung.getTenDangNhap().equals(request.getTenDangNhap().trim())) {
            nguoiDungRepository.findByTenDangNhap(request.getTenDangNhap().trim()).ifPresent(existing -> {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Tên đăng nhập đã tồn tại");
            });
            nguoiDung.setTenDangNhap(request.getTenDangNhap().trim());
        }

        if (request.getMatKhau() != null && !request.getMatKhau().isBlank()) {
            nguoiDung.setMatKhau(passwordEncoder.encode(request.getMatKhau()));
        }
        nguoiDung.setHoTen(request.getHoTen());
        nguoiDung.setSoDienThoai(request.getSoDienThoai());
        syncRoles(nguoiDung, request.getFarmRoles());

        return toDto(nguoiDungRepository.save(nguoiDung));
    }

    @Transactional
    public void delete(Long id) {
        if (!nguoiDungRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Người dùng không tồn tại");
        }
        nguoiDungRepository.deleteById(id);
    }

    private NguoiDungDto toDto(NguoiDung nguoiDung) {
        Set<RoleDto> roles = nguoiDung.getRoles().stream()
                .map(relation -> new RoleDto(
                        relation.getVaiTro().getId(),
                        relation.getVaiTro().getTenVaiTro()))
                .collect(Collectors.toSet());

        List<FarmDto> farms = nguoiDung.getRoles().stream()
                .collect(Collectors.collectingAndThen(
                        Collectors.toMap(
                                relation -> relation.getTraiGa().getId() + ":" + relation.getVaiTro().getId(),
                                this::buildFarmDto,
                                (existing, replacement) -> existing,
                                java.util.LinkedHashMap::new
                        ),
                        map -> java.util.List.copyOf(map.values())
                ));

        return new NguoiDungDto(
                nguoiDung.getId(),
                nguoiDung.getTenDangNhap(),
                nguoiDung.getHoTen(),
                nguoiDung.getSoDienThoai(),
                nguoiDung.getNgayTao(),
                roles,
                farms
        );
    }

    private void syncRoles(NguoiDung nguoiDung, List<NguoiDungFarmRoleRequest> farmRoles) {
        nguoiDung.getRoles().clear();
        if (farmRoles == null) {
            return;
        }

        for (NguoiDungFarmRoleRequest item : farmRoles) {
            TraiGa traiGa = traiGaRepository.findById(item.getTraiGaId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Trại gà không tồn tại"));
            VaiTro vaiTro = vaiTroRepository.findById(item.getVaiTroId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Vai trò không tồn tại"));

            NguoiDungTraiGa relation = new NguoiDungTraiGa();
            relation.setNguoiDung(nguoiDung);
            relation.setTraiGa(traiGa);
            relation.setVaiTro(vaiTro);
            nguoiDung.getRoles().add(relation);
        }
    }

    private FarmDto buildFarmDto(NguoiDungTraiGa relation) {
        return new FarmDto(
                relation.getTraiGa().getId(),
                relation.getTraiGa().getTenTrai(),
                relation.getTraiGa().getDiaChi(),
                relation.getVaiTro().getTenVaiTro()
        );
    }

    private String normalizeRoleName(String tenVaiTro) {
        if (tenVaiTro == null) {
            return "USER";
        }
        return tenVaiTro.trim().toUpperCase().replaceAll("[^A-Z0-9]", "_");
    }
}
