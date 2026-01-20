package com.example.VHS.dto;

import jakarta.validation.constraints.NotNull;

public class RentalRequest {

    @NotNull(message = "userId is required")
    private Long userId;

    @NotNull(message = "vhsId is required")
    private Long vhsId;

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getVhsId() {
        return vhsId;
    }

    public void setVhsId(Long vhsId) {
        this.vhsId = vhsId;
    }
}
