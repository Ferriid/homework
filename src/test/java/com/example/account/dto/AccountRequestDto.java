package com.example.account.dto;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AccountRequestDto {
    private Long id;
    private String accountNumber;
    private String accountHolderName;
    private String currency;
    private LocalDate date;
}
