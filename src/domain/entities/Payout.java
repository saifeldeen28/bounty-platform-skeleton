package domain.entities;

import java.math.BigDecimal;

public class Payout extends FinancialTransaction {
    private BigDecimal platformFee;
    private BigDecimal exchangeRate;
    private BigDecimal netAmount;
    private boolean taxHeld = false;
    private String failureReason;
    private Developer developer;

    public Payout() {
    }

    public Payout(double amount, String currency, double platformFee, double exchangeRate, String status) {
    }

    public void markFailed(String reason) {
        this.failureReason = reason;
        this.updateStatus("FAILED");
    }

    public void updateDetails(String details) {
        this.updateStatus("PENDING_RETRY");
    }

    public void markPaid() {
        this.updateStatus("PAID");
    }

    public void markCompleted(String gatewayRef) {
    }

    public void markHeldForTax() {
    }

}

