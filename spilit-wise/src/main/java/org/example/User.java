package org.example;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class User {
    private final String id;
    private final String name;
//    private final String email;


    public User(String id, String name) {
        this.id = id;
        this.name = name;
//        this.email = email;
    }
}
