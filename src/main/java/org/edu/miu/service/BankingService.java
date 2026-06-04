package org.edu.miu.service;

import org.edu.miu.model.Account;
import org.edu.miu.repository.BankRepository;

import java.util.List;
import java.util.stream.Collectors;

public class BankingService {
    private final BankRepository repository;

    public BankingService() {
        this.repository = new BankRepository();
    }

    public List<Account> getAllAccountsSortedByBalanceDesc() {
        return repository.getAllAccounts().stream()
                .sorted((a1, a2) -> Double.compare(a2.getBalance(), a1.getBalance()))
                .collect(Collectors.toList());
    }

    public List<Account> getPlatinumAccounts() {
        return repository.getAllAccounts().stream()
                .filter(account -> "Platinum".equalsIgnoreCase(account.getAccountTier()))
                .collect(Collectors.toList());
    }

    public double calculateTotalLiquidity() {
        return repository.getAllAccounts().stream()
                .mapToDouble(Account::getBalance)
                .sum();
    }
}