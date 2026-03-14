package com.lld.splitwise;

import com.lld.splitwise.entity.Group;
import com.lld.splitwise.entity.User;
import com.lld.splitwise.service.ExpenseService;
import com.lld.splitwise.service.GroupService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SplitwiseApplication implements CommandLineRunner {

	private final ExpenseService expenseService;
	private final GroupService groupService;

	public SplitwiseApplication(ExpenseService expenseService, GroupService groupService) {
		this.expenseService = expenseService;
		this.groupService = groupService;
	}

	public static void main(String[] args) {
		SpringApplication.run(SplitwiseApplication.class, args);
	}

	@Override
	public void run(String... args) {

		User userA = new User("Vasu");
		User userB = new User("Aaru");
		User userC = new User("Aaruv");

		Group groupA = groupService.createGroup(userA, "Shimla");
		groupService.addUser(groupA, userB);
		groupService.addUser(groupA, userC);

//		System.out.println(groupA);
//		System.out.println(groupService.getGroups());
//		System.out.println(groupA.getUsers());
	}
}
