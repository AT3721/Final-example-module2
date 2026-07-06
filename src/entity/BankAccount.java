package entity;

public abstract class BankAccount {
    private int accountId;
    private String accountNumber;
    private String accountHolderName;
    private String dateCreated;

    public BankAccount() {
    }

    public BankAccount(int accountId, String accountNumber, String accountHolderName, String dateCreated) {
        this.accountId = accountId;
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.dateCreated = dateCreated;
    }

    public abstract String getInformationToCSV();

    public int getAccountId() {
        return accountId;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public String getDateCreated() {
        return dateCreated;
    }

    @Override
    public String toString() {
        return "Account information: " +
                "Account ID: " + this.accountId + ", " +
                "Account Number: " + this.accountNumber + ", " +
                "Account Holder Name: " + this.accountHolderName + ", " +
                "Date Created: " + this.dateCreated + ". ";
    }
}
