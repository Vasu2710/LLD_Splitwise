package com.lld.splitwise.entity;

import lombok.Data;

import java.lang.reflect.Array;
import java.util.ArrayList;


@Data
public class Expense {

    private Integer id;
    private String expenseName;
    private Integer amount;
    private Integer groupId;
    private ArrayList<User> users;

    public Expense(Integer groupId, String expenseName, Integer amount, ArrayList<User> users){
        this.groupId = groupId;
        this.expenseName = expenseName;
        this.amount = amount;
        ;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }
}
