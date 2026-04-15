package com.example.session8_bai3.dto;

import com.example.session8_bai3.annotation.MultipleOfTenThousand;
import jakarta.validation.constraints.NotNull;

public class WithdrawDto {

    @NotNull(message = "Không được để trống")
    @MultipleOfTenThousand
    private Integer withdrawAmount;

    public Integer getWithdrawAmount() {
        return withdrawAmount;
    }

    public void setWithdrawAmount(Integer withdrawAmount) {
        this.withdrawAmount = withdrawAmount;
    }
}