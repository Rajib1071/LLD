package org.example;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Split {
    private User user;
    private double amount;

    public Split(User user, double amount) {
        this.user = user;
        this.amount = amount;
    }
}
