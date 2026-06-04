package org.edu.miu.model;

import java.time.LocalDate;
import java.time.Period;

public class Account {
    private Long accountId;
    private String accountNumber;
    private String accountType;
    private LocalDate dateOpened;
    private double balance;
    private Customer customer;

    public Account(Long accountId, String accountNumber, String accountType, String dateOpened, double balance, Customer customer) {
        this.accountId = accountId;
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.dateOpened = LocalDate.parse(dateOpened);
        this.balance = balance;
        this.customer = customer;
    }

    public Long getAccountId() { return accountId; }
    public String getAccountNumber() { return accountNumber; }
    public String getAccountType() { return accountType; }
    public LocalDate getDateOpened() { return dateOpened; }
    public double getBalance() { return balance; }
    public Customer getCustomer() { return customer; }

    public String getAccountTier() {
        // Current assignment context is 2026
        LocalDate currentDate = LocalDate.of(2026, 6, 4);
        int yearsOpened = Period.between(dateOpened, currentDate).getYears();

        if (yearsOpened >= 10 && balance >= 100000.00) {
            return "Platinum";
        } else if (yearsOpened >= 5 && balance >= 50000.00) {
            return "Gold";
        } else if (yearsOpened >= 2 && balance >= 10000.00) {
            return "Silver";
        }
        return "Standard";
    }

    public String toJson() {
        String customerJson = customer != null ? customer.toJson().replace("\n", "\n  ") : "null";
        return "{\n" +
                "  \"accountId\": " + accountId + ",\n" +
                "  \"accountNumber\": \"" + accountNumber + "\",\n" +
                "  \"accountType\": \"" + accountType + "\",\n" +
                "  \"dateOpened\": \"" + dateOpened + "\",\n" +
                "  \"balance\": " + String.format("%.2f", balance) + ",\n" +
                "  \"tier\": \"" + getAccountTier() + "\",\n" +
                "  \"customer\": " + customerJson + "\n" +
                "}";
    }
}