package org.example;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) { // Create users
        User user1 = new User("user1", "Alice");
        User user2 = new User("user2", "Bob");
        User user3 = new User("user3", "Charlie");
        User user4 = new User("user4", "David");


        // Create group
        Group group = new Group("group1", "Trip to Paris");

        // Add members to the group
        group.addMember(user1);
        group.addMember(user2);
        group.addMember(user3);
        group.addMember(user4);

        // Create splits for an expense (Alice paid for dinner)
        List<Split> splits = new ArrayList<>();
        splits.add(new Split(user2, 50.0)); // Bob owes 50
        splits.add(new Split(user3, 50.0)); // Charlie owes 50

        // Add an expense (Dinner)
        group.addExpense("expense1", 150.0, "Dinner", user1, splits);

        List<Split> splits2 = new ArrayList<>();
        splits2.add(new Split(user1, 50.0)); // Bob owes 50

        // Add an expense (Travel1)
        group.addExpense("expense2", 50.0, "Travel1", user4, splits2);

        List<Split> splits3 = new ArrayList<>();
        splits3.add(new Split(user4, 50.0)); // Bob owes 50

        // Add an expense (Travel2)
        group.addExpense("expense3", 50.0, "Travel2", user2, splits3);

        // View all transactions for group
        System.out.println("=== View All Transactions of " +group.getName()+" ===");
        group.viewTransactions();



        System.out.println("\n=== Simplify Transactions ===");
        group.simplifyDebts();

//         Settle a specific transaction
        System.out.println("\n=== Settle a Transaction ===");
        group.settleTransaction("txn-5");  // Settle the 5th transaction

        // View all transactions after settling
        System.out.println("\n=== View All Transactions After Settling ===");
        group.viewTransactions();
    }
}