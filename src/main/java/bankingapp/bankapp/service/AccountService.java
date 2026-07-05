package bankingapp.bankapp.service;

import bankingapp.bankapp.entity.Account;

import java.util.List;

public interface AccountService {
    public Account createAccount(Account account);
    public Account getAccountDetailsByAccountNumber(Long accountNumber);
    public List<Account> getAllAccountDetails();
    public Account depositAmount(Long accountNumber, double amount);
    public Account withdrawAmount(Long accountNumber, double amount);
    public void closeAccount(Long accountNumber);

}
