package com.example.account.bankaccountservice.Repository;


import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import com.example.account.bankaccountservice.Entity.BankAccount;

@Repository
public interface BankAccountRepository extends MongoRepository<BankAccount,String> {
}
