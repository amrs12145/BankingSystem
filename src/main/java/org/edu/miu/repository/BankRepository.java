package org.edu.miu.repository;

import org.edu.miu.model.Account;
import org.edu.miu.model.Customer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BankRepository {
    private final Map<Long, Customer> customers = new HashMap<>();
    private final List<Account> accounts = new ArrayList<>();

    public BankRepository() {
        seedData();
    }

    private void seedData() {
        // Load Customers
        Customer c1 = new Customer(1L, "Bob", "Jones");
        Customer c2 = new Customer(2L, "Anna", "Smith");
        Customer c3 = new Customer(3L, "Carlos", "Jimenez");

        customers.put(c1.getCustomerId(), c1);
        customers.put(c2.getCustomerId(), c2);
        customers.put(c3.getCustomerId(), c3);

        // Load Accounts
        accounts.add(new Account(1L, "AC1002", "Checking", "2016-05-17", 155900.50, c1));
        accounts.add(new Account(2L, "AS1001", "Savings", "2021-06-02", 12500.95, c1));
        accounts.add(new Account(3L, "AS1003", "Savings", "2016-07-11", 75000.00, c3));
        accounts.add(new Account(4L, "AC1004", "Checking", "2024-03-29", 11700.99, c2));
    }

    public List<Account> getAllAccounts() {
        return new ArrayList<>(accounts);
    }
}