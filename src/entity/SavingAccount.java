package entity;

public class SavingAccount extends BankAccount {
    private double savingBalance;
    private String moneyDepositDate;
    private double interestRate;
    private int savingTerm;

    public SavingAccount(int accountId, String accountNumber, String accountHolderName, String dateCreated,
                         double savingBalance, String moneyDepositDate, double interestRate, int savingTerm) {
        super(accountId, accountNumber, accountHolderName, dateCreated);
        this.savingBalance = savingBalance;
        this.moneyDepositDate = moneyDepositDate;
        this.interestRate = interestRate;
        this.savingTerm = savingTerm;
    }

    @Override
    public String getInformationToCSV() {
        String balanceStr = new java.math.BigDecimal(this.savingBalance).toPlainString();
        return getAccountId() + "," + getAccountNumber() + "," + getAccountHolderName() + "," + getDateCreated() + "," +
                balanceStr + "," + this.moneyDepositDate + "," + this.interestRate + "," + this.savingTerm;
    }

    public double getSavingBalance() {
        return savingBalance;
    }

    public String getMoneyDepositDate() {
        return moneyDepositDate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getSavingTerm() {
        return savingTerm;
    }

    @Override
    public String toString() {
        return super.toString() +
                "Saving Account Information: " +
                "Saving Balance: " + String.format("%,.0f", this.getSavingBalance()) + ", " +
                "Money Deposit Date: " + this.getMoneyDepositDate() + ", " +
                "Interest Rate: " + this.getInterestRate() + ", " +
                "Saving Term: " + this.getSavingTerm() + " months. ";
    }
}
