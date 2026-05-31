package com.bank.banking_app.controller;

import com.bank.banking_app.entity.Account;
import com.bank.banking_app.servises.AccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    // CREATE ACCOUNT
    @PostMapping
    public ResponseEntity<Account> createAccount(
            @RequestParam String ownerName,
            @RequestParam BigDecimal initialBalance
    ) {
        return ResponseEntity.ok(
                accountService.createAccount(ownerName, initialBalance)
        );
    }

    // GET ACCOUNT BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Account> getAccount(@PathVariable Long id) {
        return ResponseEntity.ok(accountService.getAccount(id));
    }

    // DEPOSIT
    @PostMapping("/{id}/deposit")
    public ResponseEntity<Account> deposit(
            @PathVariable Long id,
            @RequestParam BigDecimal amount
    ) {
        return ResponseEntity.ok(accountService.deposit(id, amount));
    }

    // WITHDRAW
    @PostMapping("/{id}/withdraw")
    public ResponseEntity<Account> withdraw(
            @PathVariable Long id,
            @RequestParam BigDecimal amount
    ) {
        return ResponseEntity.ok(accountService.withdraw(id, amount));
    }

    // TRANSFER
    @PostMapping("/transfer")
    public ResponseEntity<String> transfer(
            @RequestParam Long fromAccountId,
            @RequestParam Long toAccountId,
            @RequestParam BigDecimal amount
    ) {
        accountService.transfer(fromAccountId, toAccountId, amount);
        return ResponseEntity.ok("Transfer successful");
    }
}