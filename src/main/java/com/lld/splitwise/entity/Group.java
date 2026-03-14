package com.lld.splitwise.entity;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;


@Data
public class Group {

    private Integer id;
    private String name;
    private ArrayList<Expense> expenses;
    private ArrayList<User> users;


    public Group(User user){
        this.users = new ArrayList<>();
        this.expenses = new ArrayList<>();
        this.users.add(user);
    }
    public Group(User user, String name){
        this.users = new ArrayList<>();
        this.expenses = new ArrayList<>();
        this.users.add(user);
        this.name = name;
    }

    public ArrayList<User> getUsers(){
        return this.users;
    }
}
