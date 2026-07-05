package bankingapp.bankapp.controller;

import bankingapp.bankapp.entity.Account;
import bankingapp.bankapp.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/account")

public class AccountController {
    @Autowired
    private AccountService accountService;

    @PostMapping("/create")

    public Account createAccount(@RequestBody Account account) {
        return accountService.createAccount(account);

    }
    @GetMapping("/{accountNumber}")
    public Account getAccountByAccountNumber(@PathVariable long accountNumber) {
        Account account =accountService.getAccountDetailsByAccountNumber(accountNumber);
        return account;

    }
    @GetMapping("/getallaccounts")

    public List<Account> getAllAccountDetails() {
        return accountService.getAllAccountDetails();
    }
    @PutMapping("/deposit/{accountNumber}/{amount}")
    public Account depositAccount(@PathVariable Long accountNumber,@PathVariable Double amount) {
        Account account = accountService.depositAmount(accountNumber,amount);
        return account;
    }
    @PutMapping("/withdraw/{accountNumber}/{amount}")
    public Account withdrawAccount(@PathVariable Long accountNumber,@PathVariable Double amount) {
        Account account = accountService.withdrawAmount(accountNumber,amount);
        return account;
    }

    @DeleteMapping("/delete/{accountNumber}")

    public ResponseEntity<String> deleteAccount(@PathVariable Long accountNumber) {
        accountService.closeAccount(accountNumber);
        return ResponseEntity.ok("Account closed");

    }

}
