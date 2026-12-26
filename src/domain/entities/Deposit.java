package domain.entities;

public class Deposit extends FinancialTransaction {
    private String paymentMethod;

    public Deposit() {
    }

    public Deposit(double amount, String currency, String paymentMethod, String gatewayRef, String status) {
    }

}

