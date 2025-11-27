package com.example.account.service;

import com.example.account.dto.AccountRequestDto;
import com.example.account.dto.AccountResponseDto;
import com.example.account.AccountEntity;
import com.example.account.repository.AccountRepository;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@Data
@RequiredArgsConstructor
public class AccountService {
    private final AccountRepository accountRepository;


    public void saveAccount(AccountRequestDto accountRequestDto) {
AccountEntity accountEntity = new AccountEntity();
accountEntity.setId(accountRequestDto.getId());
accountEntity.setAccountNumber(accountRequestDto.getAccountNumber());
accountEntity.setAccountHolderName(accountRequestDto.getAccountHolderName());
accountEntity.setCurrency(accountRequestDto.getCurrency());
accountEntity.setCreatedAt(LocalDateTime.now());
    accountRepository.save(accountEntity);
    }


    public AccountResponseDto getAccountById(Long id) {
        var accountEntity = accountRepository.getById(id);
        var accountResponseDto = new AccountResponseDto();
        accountResponseDto.setAccountHolderName(accountEntity.getAccountHolderName());
        accountResponseDto.setCurrency(accountEntity.getCurrency());
        accountResponseDto.setBalance(accountEntity.getBalance());
        return accountResponseDto;
    }
    public void updateAccount(Long id, AccountRequestDto accountRequestDto) {
        var accountEntity = accountRepository.getById(id);
        accountEntity.setAccountNumber(accountRequestDto.getAccountNumber());
        accountEntity.setAccountHolderName(accountRequestDto.getAccountHolderName());
        accountEntity.setCurrency(accountRequestDto.getCurrency());
        accountEntity.setCreatedAt(LocalDateTime.now());
        accountRepository.save(accountEntity);
    }

    public void  deleteAccount(Long id) {
        var accountEntity = accountRepository.getById(id);
        accountEntity.setAccountNumber("");
        accountRepository.save(accountEntity);
    }


}
