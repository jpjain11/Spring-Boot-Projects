package com.example.account.bankaccountservice.Repository;

import com.example.account.bankaccountservice.Entity.BankTransaction;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BankTransactionRepository extends MongoRepository<BankTransaction,String> {

}
