package com.example.SecurityP04.Entity;

import java.util.List;

public class UserListRequest {
    private List<UserRequest> users;

    public UserListRequest(List<UserRequest> users) {
        this.users = users;
    }

    public List<UserRequest> getUsers() {
        return users;
    }

    public void setUsers(List<UserRequest> users) {
        this.users = users;
    }
}
