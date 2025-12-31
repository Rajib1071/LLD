package org.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Splitwise Service Class
class SpiltwiseService {
    private Map<String, Group> groups;
    private Map<String, User> users;


    public SpiltwiseService() {
        groups = new HashMap<>();
        users = new HashMap<>();
    }

    public void createUser(String userId, String name) {
        User user = new User(userId, name);
        users.put(userId, user);

    }

    public void  createGroup(String groupId, String name) {
        Group group = new Group(groupId, name);
        groups.put(groupId, group);
    }

}
