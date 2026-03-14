package com.lld.splitwise.service;

import com.lld.splitwise.entity.Group;
import com.lld.splitwise.entity.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class GroupService {

    List<Group> groups;

    public GroupService(){
        this.groups = new ArrayList<>();
    }

    public List<Group> getGroups() {
        return groups;
    }

    public Group createGroup(User user, String name){

        Group group = new Group(user, name);
        groups.add(group);
        System.out.println("Group created successfully!!");
        return group;
    }
    public void addUser(Group group, User user){
        group.getUsers().add(user);
        System.out.println("User added successfully!!");
    }

}
