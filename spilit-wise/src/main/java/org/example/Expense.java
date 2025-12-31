package org.example;

import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Getter
@Setter
public class Expense {
    private String expenseId;
    private double amount;
    private String description;
    private User createdBy;
//    private List<User> participants;
    private List<Split> splits;

    // Constructor
    public Expense(String expenseId, double amount, String description, User createdBy, List<Split> splits) {
        this.expenseId = expenseId;
        this.amount = amount;
        this.description = description;
        this.createdBy = createdBy;
//        this.participants = participants;
        this.splits = splits;
    }
    public void addSplit(Split split) {
        splits.add(split);
    }

}
