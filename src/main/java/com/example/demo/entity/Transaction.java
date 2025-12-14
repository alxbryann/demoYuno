package com.example.demo.entity;

public class Transaction {

    private String transactionId;
    private double amount;
    private String currency;
    private String customerId;
    private String status;

    public Transaction(String transactionId, double amount, String currency, String customerId, String status) {
        this.transactionId = transactionId;
        this.amount = amount;
        this.currency = currency;
        this.customerId = customerId;
        this.status = status;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public String getStatus(){
        return status;
    }
}
