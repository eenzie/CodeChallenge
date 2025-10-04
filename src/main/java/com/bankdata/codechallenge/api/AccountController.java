package com.bankdata.codechallenge.api;

import com.bankdata.codechallenge.application.*;
import com.bankdata.codechallenge.domain.Account;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    private final AccountService accountService; //injects interface

    //DI constructor
    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping
    public AccountDto createAccount(@RequestBody AccountDto accountDto) {
        var account = accountService.createAccount(accountDto.getName(), accountDto.getBalance());
        return new AccountDto(account.getId(), account.getName(), account.getBalance());
    }

//    @PostMapping
//    //Exposes domain entity to client. Should be mapped to AccountDto.
//    public Account createAccount(@RequestBody Account account) {
//        return accountService.createAccount(account.getName(), account.getBalance());
//    }

    @GetMapping("/{id}")
    public Account getAccount(@PathVariable Long id) {
        //TODO: Authentication implementation to ensure user is account owner
        //Currently returns account regardless of authentication
        return accountService.getAccount(id);
    }

    @GetMapping
    //Exposes domain entity to client. Should be mapped to DTO.
    public List<Account> listAccounts() {
        //TODO: Authentication implementation to ensure user is account owner
        //Currently returns accounts regardless of authentication
        return accountService.getAllAccounts();
    }

    @PostMapping("/transfer")
    public void transfer(@RequestBody TransferDto transferDto) {
        //TODO: Authentication implementation to ensure user is account owner
        //Currently returns accounts regardless of authentication
        accountService.transfer(transferDto.getFromId(), transferDto.getToId(), transferDto.getAmount());
    }

}
