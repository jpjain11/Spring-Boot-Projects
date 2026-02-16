package com.example.account.bankaccountservice.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table
public class BankTransaction {

    @Id
    private String TransactionId;

    private String accountId;

    private String description;

    private LocalDateTime timestamp;

    private String type;


    private Long amount;

    private String status;

    public BankTransaction(String transactionId, String accountId, String description, LocalDateTime timestamp, String type, Long amount, String status) {
        TransactionId = transactionId;
        this.accountId = accountId;
        this.description = description;
        this.timestamp = timestamp;
        this.type = type;
        this.amount = amount;
        this.status = status;
    }


    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getAmount() {
        return amount;
    }

    public void setAmount(Long amount) {
        this.amount = amount;
    }


    public String getTransactionId() {
        return TransactionId;
    }

    public void setTransactionId(String transactionId) {
        TransactionId = transactionId;
    }


    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
