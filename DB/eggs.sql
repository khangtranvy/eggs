-- phpMyAdmin SQL Dump
-- version 5.2.0
-- https://www.phpmyadmin.net/
--
-- Máy chủ: 127.0.0.1
-- Thời gian đã tạo: Th5 16, 2026 lúc 12:58 PM
-- Phiên bản máy phục vụ: 10.4.25-MariaDB
-- Phiên bản PHP: 8.1.10

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Cơ sở dữ liệu: `eggs`
--

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `ban_trung`
--

CREATE TABLE `ban_trung` (
  `id` bigint(20) NOT NULL,
  `lo_trung_id` bigint(20) DEFAULT NULL,
  `ngay_ban` date DEFAULT NULL,
  `so_luong` int(11) DEFAULT NULL,
  `gia` decimal(10,2) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Đang đổ dữ liệu cho bảng `ban_trung`
--

INSERT INTO `ban_trung` (`id`, `lo_trung_id`, `ngay_ban`, `so_luong`, `gia`) VALUES
(1, 1, '2026-05-09', 10, '300.00');

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `dan_ga`
--

CREATE TABLE `dan_ga` (
  `id` bigint(20) NOT NULL,
  `trai_ga_id` bigint(20) DEFAULT NULL,
  `ten_dan` varchar(100) DEFAULT NULL,
  `ngay_bat_dau` date DEFAULT NULL,
  `so_luong_ban_dau` int(11) DEFAULT NULL,
  `ghi_chu` text DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Đang đổ dữ liệu cho bảng `dan_ga`
--

INSERT INTO `dan_ga` (`id`, `trai_ga_id`, `ten_dan`, `ngay_bat_dau`, `so_luong_ban_dau`, `ghi_chu`) VALUES
(1, 1, 'Đàn gà 1 (trại 1)', '2026-05-09', 100, 'Gà đã 2 tháng tuổi'),
(2, 2, 'Đàn gà 1 (trại 2)', '2026-05-09', 200, 'Gà đã 2 tháng tuổi'),
(3, 2, 'Đàn gà 2 (trại 2)', '2026-05-09', 300, 'Gà đã 2 tháng tuổi');

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `lo_trung`
--

CREATE TABLE `lo_trung` (
  `id` bigint(20) NOT NULL,
  `dan_ga_id` bigint(20) DEFAULT NULL,
  `ngay_thu` date DEFAULT NULL,
  `so_luong` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Đang đổ dữ liệu cho bảng `lo_trung`
--

INSERT INTO `lo_trung` (`id`, `dan_ga_id`, `ngay_thu`, `so_luong`) VALUES
(1, 1, '2026-05-09', 90),
(2, 1, '2026-05-08', 98),
(3, 2, '2026-05-08', 200),
(4, 3, '2026-05-08', 300),
(5, 3, '2026-05-09', 300);

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `nguoi_dung`
--

CREATE TABLE `nguoi_dung` (
  `id` bigint(20) NOT NULL,
  `ten_dang_nhap` varchar(50) NOT NULL,
  `mat_khau` varchar(255) NOT NULL,
  `ho_ten` varchar(100) DEFAULT NULL,
  `so_dien_thoai` varchar(20) DEFAULT NULL,
  `ngay_tao` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Đang đổ dữ liệu cho bảng `nguoi_dung`
--

INSERT INTO `nguoi_dung` (`id`, `ten_dang_nhap`, `mat_khau`, `ho_ten`, `so_dien_thoai`, `ngay_tao`) VALUES
(1, 'admin', '123456', 'Admin', '0944899580', '2026-05-07 16:32:39');

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `nguoi_dung_trai_ga`
--

CREATE TABLE `nguoi_dung_trai_ga` (
  `id` bigint(20) NOT NULL,
  `nguoi_dung_id` bigint(20) DEFAULT NULL,
  `trai_ga_id` bigint(20) DEFAULT NULL,
  `vai_tro_id` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Đang đổ dữ liệu cho bảng `nguoi_dung_trai_ga`
--

INSERT INTO `nguoi_dung_trai_ga` (`id`, `nguoi_dung_id`, `trai_ga_id`, `vai_tro_id`) VALUES
(1, 1, 1, 1),
(2, 1, 2, 1);

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `trai_ga`
--

CREATE TABLE `trai_ga` (
  `id` bigint(20) NOT NULL,
  `ten_trai` varchar(100) DEFAULT NULL,
  `dia_chi` varchar(255) DEFAULT NULL,
  `ngay_tao` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Đang đổ dữ liệu cho bảng `trai_ga`
--

INSERT INTO `trai_ga` (`id`, `ten_trai`, `dia_chi`, `ngay_tao`) VALUES
(1, 'Trại Gà 01', 'Hà Nội', '2026-05-07 16:37:45'),
(2, 'Trại 2', 'Thái Nguyên', '2026-05-07 11:01:21');

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `vai_tro`
--

CREATE TABLE `vai_tro` (
  `id` int(11) NOT NULL,
  `ten_vai_tro` varchar(50) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Đang đổ dữ liệu cho bảng `vai_tro`
--

INSERT INTO `vai_tro` (`id`, `ten_vai_tro`) VALUES
(1, 'ADMIN');

--
-- Chỉ mục cho các bảng đã đổ
--

--
-- Chỉ mục cho bảng `ban_trung`
--
ALTER TABLE `ban_trung`
  ADD PRIMARY KEY (`id`),
  ADD KEY `FK6ikhht7bi5w3mdn3nhi36bods` (`lo_trung_id`);

--
-- Chỉ mục cho bảng `dan_ga`
--
ALTER TABLE `dan_ga`
  ADD PRIMARY KEY (`id`),
  ADD KEY `FKp8qvc57fpk2gl5r3cgewi7d48` (`trai_ga_id`);

--
-- Chỉ mục cho bảng `lo_trung`
--
ALTER TABLE `lo_trung`
  ADD PRIMARY KEY (`id`),
  ADD KEY `FK968fh7yv2i5alqp2xhq3oxi9n` (`dan_ga_id`);

--
-- Chỉ mục cho bảng `nguoi_dung`
--
ALTER TABLE `nguoi_dung`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `ten_dang_nhap` (`ten_dang_nhap`);

--
-- Chỉ mục cho bảng `nguoi_dung_trai_ga`
--
ALTER TABLE `nguoi_dung_trai_ga`
  ADD PRIMARY KEY (`id`),
  ADD KEY `FKd0rgr8va8w7voetsqd37om8l3` (`nguoi_dung_id`),
  ADD KEY `FKrvcxjbjqcn9uu7eb04vmfar3u` (`trai_ga_id`),
  ADD KEY `FK8t70i75yfwsgk3d4nc1oa1mep` (`vai_tro_id`);

--
-- Chỉ mục cho bảng `trai_ga`
--
ALTER TABLE `trai_ga`
  ADD PRIMARY KEY (`id`);

--
-- Chỉ mục cho bảng `vai_tro`
--
ALTER TABLE `vai_tro`
  ADD PRIMARY KEY (`id`);

--
-- AUTO_INCREMENT cho các bảng đã đổ
--

--
-- AUTO_INCREMENT cho bảng `ban_trung`
--
ALTER TABLE `ban_trung`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- AUTO_INCREMENT cho bảng `dan_ga`
--
ALTER TABLE `dan_ga`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT cho bảng `lo_trung`
--
ALTER TABLE `lo_trung`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT cho bảng `nguoi_dung`
--
ALTER TABLE `nguoi_dung`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- AUTO_INCREMENT cho bảng `nguoi_dung_trai_ga`
--
ALTER TABLE `nguoi_dung_trai_ga`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT cho bảng `trai_ga`
--
ALTER TABLE `trai_ga`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT cho bảng `vai_tro`
--
ALTER TABLE `vai_tro`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- Các ràng buộc cho các bảng đã đổ
--

--
-- Các ràng buộc cho bảng `ban_trung`
--
ALTER TABLE `ban_trung`
  ADD CONSTRAINT `FK6ikhht7bi5w3mdn3nhi36bods` FOREIGN KEY (`lo_trung_id`) REFERENCES `lo_trung` (`id`);

--
-- Các ràng buộc cho bảng `dan_ga`
--
ALTER TABLE `dan_ga`
  ADD CONSTRAINT `FKp8qvc57fpk2gl5r3cgewi7d48` FOREIGN KEY (`trai_ga_id`) REFERENCES `trai_ga` (`id`);

--
-- Các ràng buộc cho bảng `lo_trung`
--
ALTER TABLE `lo_trung`
  ADD CONSTRAINT `FK968fh7yv2i5alqp2xhq3oxi9n` FOREIGN KEY (`dan_ga_id`) REFERENCES `dan_ga` (`id`);

--
-- Các ràng buộc cho bảng `nguoi_dung_trai_ga`
--
ALTER TABLE `nguoi_dung_trai_ga`
  ADD CONSTRAINT `FK8t70i75yfwsgk3d4nc1oa1mep` FOREIGN KEY (`vai_tro_id`) REFERENCES `vai_tro` (`id`),
  ADD CONSTRAINT `FKd0rgr8va8w7voetsqd37om8l3` FOREIGN KEY (`nguoi_dung_id`) REFERENCES `nguoi_dung` (`id`),
  ADD CONSTRAINT `FKrvcxjbjqcn9uu7eb04vmfar3u` FOREIGN KEY (`trai_ga_id`) REFERENCES `trai_ga` (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
