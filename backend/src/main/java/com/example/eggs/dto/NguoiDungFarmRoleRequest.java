package com.example.eggs.dto;

import jakarta.validation.constraints.NotNull;

public class NguoiDungFarmRoleRequest {

    @NotNull(message = "ID trại gà không được để trống")
    private Long traiGaId;

    @NotNull(message = "ID vai trò không được để trống")
    private Integer vaiTroId;

    public NguoiDungFarmRoleRequest() {
    }

    public Long getTraiGaId() {
        return traiGaId;
    }

    public void setTraiGaId(Long traiGaId) {
        this.traiGaId = traiGaId;
    }

    public Integer getVaiTroId() {
        return vaiTroId;
    }

    public void setVaiTroId(Integer vaiTroId) {
        this.vaiTroId = vaiTroId;
    }
}
