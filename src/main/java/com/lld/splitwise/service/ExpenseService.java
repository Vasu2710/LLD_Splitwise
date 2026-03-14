package com.lld.splitwise.service;

import com.lld.splitwise.entity.Expense;
import com.lld.splitwise.entity.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class ExpenseService {


    public int addExpense(Integer groupId, String expenseName, Integer amount, ArrayList<User> users){

        Expense expense = new Expense(groupId, expenseName, amount, users);
        return expense.getId();
    }
    public void deleteExpense(Integer groupId, Integer expenseId){

    }
}
