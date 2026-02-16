package com.example.account.bankaccountservice.Service;

import com.example.account.bankaccountservice.Entity.BankAccount;
import com.example.account.bankaccountservice.Entity.BankTransaction;
import com.example.account.bankaccountservice.Repository.BankAccountRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BankAccountService {


    private enum status{
        SUCcESS,PENDING,FAILED
    }

    private enum type{
        DEPOSIT,WITHDRAW,Transfer,Payment,ATM,Check
    }


    private BankAccountRepository bankAccountRepository;


    public String getAccountNumber(String accountNumber){
        Optional<BankAccount> account= bankAccountRepository.findById(accountNumber);

        if(account.isPresent()){
            BankAccount acc=new BankAccount(account.get().getAccountNumber(),account.get().getAccountHolderName(),account.get().getBalance());
        }

        return null;
    }

    public Long processAmount(String fromAccount, String mode, String process,Long amount){
        Optional<BankAccount> account= bankAccountRepository.findById(fromAccount);

        if(account.isPresent()){
            BankAccount acc=new BankAccount(account.get().getAccountNumber(),account.get().getAccountHolderName(),account.get().getBalance());

        }

        return null;
    }

    public List<BankTransaction> getAllTransaction(String accountNumber){
        return null;
    }
}
