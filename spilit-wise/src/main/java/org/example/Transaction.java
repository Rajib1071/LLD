package org.example;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
class Transaction {
    private String transactionId;
    private User from;
    private User to;
    private double amount;
    private TransactionStatus status;  // Add status field


    public Transaction(User from, User to, double amount, String transactionId) {
        this.from = from;
        this.to = to;
        this.amount = amount;
        this.transactionId = transactionId;
        this.status = TransactionStatus.PENDING;
    }

    @Override
    public String toString() {
        return from.getName() + " owes " + to.getName() + ": " + amount;
    }
}
