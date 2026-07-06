package entity;

public class PaymentAccount extends BankAccount {
    private String cardNumber;
    private double paymentBalance;

    public PaymentAccount(int accountId, String accountNumber, String accountHolderName, String dateCreated,
                          String cardNumber, double accountBalance) {
        super(accountId, accountNumber, accountHolderName, dateCreated);
        this.cardNumber = cardNumber;
        this.paymentBalance = accountBalance;
    }


    @Override
    public String getInformationToCSV() {
        String balanceStr = new java.math.BigDecimal(this.paymentBalance).toPlainString();
        return getAccountId() + "," + getAccountNumber() + "," + getAccountHolderName() + "," + getDateCreated() + "," +
                this.cardNumber + "," + balanceStr;
    }

    public double getPaymentBalance() {
        return paymentBalance;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    @Override
    public String toString() {
        return super.toString() +
                "Payment Account Information: " +
                "Card Number: " + this.getCardNumber() + ", " +
                "Payment Balance: " + String.format("%,.0f", this.getPaymentBalance()) + ". ";
    }
}
