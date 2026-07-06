import service.BankAccountService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BankAccountService service = new BankAccountService();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n --- Bank Account Management ---");
            System.out.println("1. Add new bank account");
            System.out.println("2. Delete a bank account");
            System.out.println("3. View all bank accounts");
            System.out.println("4. Search for a bank account");
            System.out.println("5. Exit");
            System.out.print("Please select an option (1-5): ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.println("--- Add New Bank Account ---");
                    service.addNewAccount();
                    break;
                case "2":
                    System.out.println("--- Delete Bank Account ---");
                    service.deleteAccount();
                    break;
                case "3":
                    System.out.println("--- View All Bank Accounts ---");
                    service.viewAllAccount();
                    break;
                case "4":
                    System.out.println("--- Search Bank Account ---");
                    service.searchAccount();
                    break;
                case "5":
                case "":
                    System.out.println("Exiting the program. Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid option. Please select a number between 1 and 5.");
            }
        }
    }
}
