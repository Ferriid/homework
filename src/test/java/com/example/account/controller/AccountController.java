package com.example.account.controller;

import com.example.account.dto.AccountRequestDto;
import com.example.account.dto.AccountResponseDto;
import com.example.account.repository.AccountRepository;
import com.example.account.service.AccountService;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
@ComponentScan
@Data
@RequiredArgsConstructor
@RestController
@RequestMapping("/account")
public class AccountController {

        private final AccountService accountService;



        @GetMapping("/{id}")
        public AccountResponseDto getAccount(@PathVariable long id) {
            return accountService.getAccountById(id);
        }
        @ResponseStatus (HttpStatus.CREATED)
         @PostMapping()
         public void createAccount(@RequestBody AccountRequestDto accountRequestDto) {
           accountService.saveAccount(accountRequestDto);
         }

         @PutMapping("/{id}")
        public void updateAccount(@PathVariable long id, @RequestBody AccountRequestDto accountRequestDto) {
            accountService.updateAccount(id, accountRequestDto);
         }

    }