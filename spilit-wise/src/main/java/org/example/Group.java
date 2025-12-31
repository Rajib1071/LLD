package org.example;

import lombok.Getter;
import lombok.Setter;

import java.util.*;
@Getter
@Setter
public class Group {
    private String groupId;
    private String name;
    private List<User> members;
    private List<Expense> expenses;
    private List<Transaction> transactions;
    private static int transactionCounter = 1;
    // Constructor

    private String generateTransactionId() {
        return "txn-" + transactionCounter++;  // Generate "txn-1", "txn-2", etc.
    }
    public Group(String groupId, String name) {
        this.groupId = groupId;
        this.name = name;
        this.members = new ArrayList<>();
        this.expenses = new ArrayList<>();
        this.transactions = new ArrayList<>();
    }
    // Add Member to Group
    public void addMember(User user) {
        if (!members.contains(user)) {
            members.add(user);
        }
    }

    // Add Expense to Group

    public void addExpense(String expenseId, double amount, String description, User createdBy, List<Split> splits) {
        Expense expense = new Expense(expenseId, amount, description, createdBy, splits);
        expenses.add(expense);
        updateTransactions(expense);
    }

    private void updateTransactions(Expense expense) {
        // Iterate through splits to generate transactions
        for (Split split : expense.getSplits()) {
            User fromUser = expense.getCreatedBy();
            User toUser = split.getUser();
            double amount = split.getAmount();

            if (fromUser != toUser) {
                // Create transaction
                Transaction transaction = new Transaction(fromUser, toUser, amount, generateTransactionId());
                transactions.add(transaction);
            }
        }
    }
    //settle


    // Simplify debts between members and create reduced transactions
    public void simplifyDebts() {
        Map<User, Double> netBalance = new HashMap<>();

        // Step 1: Calculate net balance for each user
        for (Transaction transaction : transactions) {
            User crediator = transaction.getFrom();
            User debiator = transaction.getTo();

            netBalance.put(crediator, netBalance.getOrDefault(crediator, 0.0) + transaction.getAmount());
            netBalance.put(debiator, netBalance.getOrDefault(debiator, 0.0) - transaction.getAmount());
        }

        // Step 2: Categorize users into creditors and debtors
        PriorityQueue<User> creditors = new PriorityQueue<>((a, b) -> Double.compare(netBalance.get(b), netBalance.get(a)));  // Max-heap for creditors
        PriorityQueue<User> debtors = new PriorityQueue<>((a, b) -> Double.compare(netBalance.get(b), netBalance.get(a)));   // Max-heap for debtors
        
        for (Map.Entry<User, Double> entry : netBalance.entrySet()) {
            User user = entry.getKey();
            double balance = entry.getValue();

            if (balance > 0) {
                creditors.offer(user);  // Positive balance -> Creditor
            } else if (balance < 0) {
                debtors.offer(user);  // Negative balance -> Debtor (absolute value)
            }
        }

        // Step 3: Generate reduced transactions (no balance updates)
        List<Transaction> simplifiedTransactions = new ArrayList<>();

        while (!creditors.isEmpty() && !debtors.isEmpty()) {
            User creditor = creditors.poll();
            User debtor = debtors.poll();

            double settledAmount = Math.min(Math.abs(netBalance.get(creditor)), Math.abs(netBalance.get(debtor)));


            Transaction simplifiedTransaction = new Transaction(debtor, creditor, settledAmount, generateTransactionId());
            simplifiedTransactions.add(simplifiedTransaction);

            // Update remaining amounts (but don't update balances)
            // Update net balance values (but don't update actual balances, just simplify)
            netBalance.put(creditor, netBalance.get(creditor) - settledAmount);
            netBalance.put(debtor, netBalance.get(debtor) + settledAmount);

            // If the creditor still has a balance left, put them back into the queue
            if (netBalance.get(creditor) > 0) creditors.offer(creditor);
            // If the debtor still owes money, put them back into the queue
            if (netBalance.get(debtor) > 0) debtors.offer(debtor);
        }

        // Return the simplified transactions (list of reduced transactions)
        transactions=simplifiedTransactions;
    }

    // Settle method to zero out the debts for a specific transaction by ID
    public void settleTransaction(String transactionId) {
        // Find the transaction with the given transactionId
        Transaction transactionToSettle = null;
        for (Transaction transaction : transactions) {
            if (transaction.getTransactionId().equals(transactionId)) {
                transactionToSettle = transaction;
                break;
            }
        }

        if (transactionToSettle == null) {
            System.out.println("Transaction with ID " + transactionId + " not found.");
            return;
        }

        // Process the settlement of this specific transaction
        User fromUser = transactionToSettle.getFrom();
        User toUser = transactionToSettle.getTo();
        double amount = transactionToSettle.getAmount();

        // Mark the transaction as settled
        System.out.println(toUser.getName() + " settles the debt by paying " + amount + " to " + fromUser.getName());

        // Optionally, remove or update the transaction after settlement
//        transactions.remove(transactionToSettle);
        transactionToSettle.setStatus(TransactionStatus.COMPLETED);
    }

    // View all transactions
    public void viewTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions available.");
            return;
        }

        System.out.println("Transactions in group: " + name);
        for (Transaction transaction : transactions) {
            System.out.println("Transaction ID: " + transaction.getTransactionId() +
                    ", From: " + transaction.getFrom().getName() +
                    ", To: " + transaction.getTo().getName() +
                    ", Amount: " + transaction.getAmount() +
                    ", Status: " + transaction.getStatus());
        }
    }



}
