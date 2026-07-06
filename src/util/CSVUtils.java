package util;

import entity.BankAccount;
import entity.PaymentAccount;
import entity.SavingAccount;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CSVUtils {
    private static final String FILE_PATH = "data/bank_accounts.csv";

    public static void writeToFile(List<BankAccount> accountList) {
        File file = new File(FILE_PATH);
        if (file.getParentFile() != null && !file.getParentFile().exists()) {
            if (!file.getParentFile().mkdirs()) {
                System.err.println("Error creating directory!");
            }
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_PATH))) {
            for (BankAccount account : accountList) {
                bw.write(account.getInformationToCSV());
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error writing to file: " + e.getMessage());
        }
    }

    public static List<BankAccount> readFromFile() {
        List<BankAccount> accountList = new ArrayList<>();
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            return accountList;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                String[] data = line.split(",");

                int accountID = Integer.parseInt(data[0]);
                String accountNumber = data[1];
                String accountHolderName = data[2];
                String createdDate = (data[3]);

                if (data.length == 8) {
                    double savingBalance = Double.parseDouble(data[4]);
                    String moneyDepositDate = data[5];
                    double interestRate = Double.parseDouble(data[6]);
                    int savingTerm = Integer.parseInt(data[7]);

                    SavingAccount savingAccount = new SavingAccount(accountID, accountNumber, accountHolderName, createdDate, savingBalance, moneyDepositDate, interestRate, savingTerm);
                    accountList.add(savingAccount);
                } else if (data.length == 6) {
                    String cardNumber = data[4];
                    double cardBalance = Double.parseDouble(data[5]);

                    PaymentAccount paymentAccount = new PaymentAccount(accountID, accountNumber, accountHolderName, createdDate, cardNumber, cardBalance);
                    accountList.add(paymentAccount);
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading from file: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.err.println("Error parsing number from file: " + e.getMessage());
        }
        return accountList;
    }
}
