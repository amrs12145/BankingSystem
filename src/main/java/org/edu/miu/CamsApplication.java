package org.edu.miu;

import org.edu.miu.model.Account;
import org.edu.miu.service.BankingService;

import java.util.List;
import java.util.stream.Collectors;

public class CamsApplication {
    public static void main(String[] args) {
        BankingService bankingService = new BankingService();

        System.out.println("=================================================");
        System.out.println("Welcome to Customer-Accounts Management System!");
        System.out.println("=================================================\n");

        // Use-Case 1: All Accounts Descending Order + Liquidity Position
        System.out.println("Task 1: JSON Array of All Accounts Data, sorted by Balance in descending order.");
        List<Account> allAccounts = bankingService.getAllAccountsSortedByBalanceDesc();
        printAccountJsonArray(allAccounts);

        System.out.printf("\n>>> Total Bank Liquidity Position: $%,.2f <<<\n\n", bankingService.calculateTotalLiquidity());
        System.out.println("-------------------------------------------------\n");

        // Use-Case 2: Platinum Accounts Only
        System.out.println("Task 2: JSON Array of Only Platinum Tier Accounts.");
        List<Account> platinumAccounts = bankingService.getPlatinumAccounts();
        printAccountJsonArray(platinumAccounts);
        System.out.println();
    }

    private static void printAccountJsonArray(List<Account> accounts) {
        String jsonArray = accounts.stream()
                .map(Account::toJson)
                .map(json -> json.replace("\n", "\n  "))
                .collect(Collectors.joining(",\n  ", "[\n  ", "\n]"));
        System.out.println(jsonArray);
    }
}