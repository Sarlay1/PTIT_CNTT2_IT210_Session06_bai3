package com.example.session8_bai3.controller;


import com.example.session8_bai3.dto.WithdrawDto;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/withdraw")
public class WithdrawController {

    @PostMapping
    public String withdraw(@Valid @RequestBody WithdrawDto dto) {
        return "Rút tiền thành công";
    }

}