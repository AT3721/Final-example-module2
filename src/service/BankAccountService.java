package service;

import entity.BankAccount;
import entity.PaymentAccount;
import entity.SavingAccount;
import exception.NotFoundBankAccountException;
import util.CSVUtils;

import java.util.List;
import java.util.Scanner;

public class BankAccountService {
    private final Scanner scanner = new Scanner(System.in);

    public void viewAllAccount() {
        List<BankAccount> accountList = CSVUtils.readFromFile();
        if (accountList.isEmpty()) {
            System.out.println("No bank accounts found.");
            return;
        }
        System.out.println("List of Bank Accounts:");
        for (BankAccount account : accountList) {
            System.out.println(account);
        }
    }

    public void searchAccount() {
        List<BankAccount> accountList = CSVUtils.readFromFile();
        System.out.print("Enter account number/holder name to search: ");
        String keyword = scanner.nextLine().trim().toLowerCase();

        boolean found = false;

        System.out.println("Search Results:");
        for (BankAccount account : accountList) {
            if (account.getAccountNumber().toLowerCase().contains(keyword) ||
                    account.getAccountHolderName().toLowerCase().contains(keyword)) {
                System.out.println(account);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No matching bank accounts found!");
        }
    }

    public void deleteAccount() {
        while (true) {
            List<BankAccount> accountList = CSVUtils.readFromFile();
            System.out.print("Enter account number to delete (or press Enter to exit): ");
            String accountNumber = scanner.nextLine().trim();

            if (accountNumber.isEmpty()) {
                return;
            }

            try {
                BankAccount foundAccount = null;
                for (BankAccount account : accountList) {
                    if (account.getAccountNumber().equals(accountNumber)) {
                        foundAccount = account;
                        break;
                    }
                }

                if (foundAccount == null) {
                    throw new NotFoundBankAccountException("Account:" + accountNumber + " does not exist!");
                }

                System.out.println("Are you sure you want to delete this account?");
                System.out.println(foundAccount);
                System.out.print("Enter your choice (Yes/No): ");
                String confirm = scanner.nextLine().trim();

                if (confirm.equalsIgnoreCase("Yes")) {
                    accountList.remove(foundAccount);
                    CSVUtils.writeToFile(accountList);
                    System.out.println("Account deleted successfully!");
                    viewAllAccount();
                    return;
                } else {
                    System.out.println("Deletion cancelled.");
                    return;
                }
            } catch (Exception e) {
                System.err.println(e.getMessage());
                System.out.println("Please try again.");
            }
        }
    }

    public void addNewAccount() {
        List<BankAccount> accountList = CSVUtils.readFromFile();

        int nextId = 1;
        if (!accountList.isEmpty()) {
            nextId = accountList.get(accountList.size() - 1).getAccountId() + 1;
        }

        System.out.println("Select account type to add:");
        System.out.println("1. Saving Account");
        System.out.println("2. Payment Account");
        System.out.print("Enter your choice (1 or 2): ");
        String choice = scanner.nextLine().trim();

        if (!choice.equals("1") && !choice.equals("2")) {
            System.out.println("Invalid choice. Please try again.");
            return;
        }

        String accountNumber = getNonEmptyInput("Enter account number: ");
        String accountHolderName = getNonEmptyInput("Enter account holder name: ");
        String createdDate = getNonEmptyInput("Enter created date (DD-MM-YYYY): ");

        if (choice.equals("1")) {
            double savingBalance = getPositiveDoubleInput("Enter saving balance: ");
            String moneyDepositDate = getNonEmptyInput("Enter money deposit date (DD-MM-YYYY): ");
            double interestRate = getPositiveDoubleInput("Enter interest rate (%): ");
            int savingTerm = (int) getPositiveDoubleInput("Enter saving term (months): ");

            SavingAccount newSavingAccount = new SavingAccount(nextId, accountNumber, accountHolderName, createdDate, savingBalance, moneyDepositDate, interestRate, savingTerm);
            accountList.add(newSavingAccount);
        } else {
            String cardNumber = getNonEmptyInput("Enter card number: ");
            double cardBalance = getPositiveDoubleInput("Enter card balance: ");

            PaymentAccount newPaymentAccount = new PaymentAccount(nextId, accountNumber, accountHolderName, createdDate, cardNumber, cardBalance);
            accountList.add(newPaymentAccount);
        }
        CSVUtils.writeToFile(accountList);
        System.out.println("New account added successfully!");
    }

    private String getNonEmptyInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("This field cannot be empty!");
        }
    }

    private double getPositiveDoubleInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double input = Double.parseDouble(scanner.nextLine().trim());
                if (input > 0) {
                    return input;
                }
                System.out.println("Please enter a positive number!");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid number.");
            }
        }
    }
}
