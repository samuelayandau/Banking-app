package bankingapp.bankapp.service;

import bankingapp.bankapp.entity.Account;
import bankingapp.bankapp.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AccountServiceImp implements AccountService{
    @Autowired
    private AccountRepository accountRepository;

    @Override
    public Account createAccount(Account account) {
        return accountRepository.save(account);
    }

    @Override
    public Account getAccountDetailsByAccountNumber(Long accountNumber) {
       Optional<Account> account = accountRepository.findById(accountNumber);
       if(account.isEmpty()){
           throw new RuntimeException("Account not found");
       }
       return account.get();
    }

    @Override
    public List<Account> getAllAccountDetails() {
        return accountRepository.findAll();
    }

    @Override
    public Account depositAmount(Long accountNumber, double amount) {
        Optional<Account>  account= accountRepository.findById(accountNumber);
        if(account.isEmpty()){
            throw new RuntimeException("Account not found");
        }

        Account accountPresent = account.get();
        Double totalBalance= accountPresent.getAccount_balance()+amount;
        accountPresent.setAccount_balance(totalBalance);
        accountRepository.save(accountPresent);
        return accountPresent;

    }

    @Override
    public Account withdrawAmount(Long accountNumber, double amount) {
        Optional<Account>  account= accountRepository.findById(accountNumber);
        if(account.isEmpty()){
            throw new RuntimeException("account not found");
        }
        Account AccountPresent = account.get();
        Double accountBalance = AccountPresent.getAccount_balance() - amount;
        AccountPresent.setAccount_balance(accountBalance);
        accountRepository.save(AccountPresent);
        return AccountPresent;
    }

    @Override
    public void closeAccount(Long accountNumber) {
        getAccountDetailsByAccountNumber(accountNumber);
        accountRepository.deleteById(accountNumber);
    }
}
