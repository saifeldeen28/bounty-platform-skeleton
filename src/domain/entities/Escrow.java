package domain.entities;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Escrow {
    private String escrowID;
    private BigDecimal heldAmount;
    private String currency;
    private String status;
    private Bounty bounty;
    private List<FinancialTransaction> transactions;

    public Escrow() {
        this.transactions = new ArrayList<>();
    }

    public Escrow(double amount, String currency) {
        this.transactions = new ArrayList<>();
    }

    public Refund refund(BigDecimal amount) {
        return new Refund();
    }

    public Deposit recordDeposit(double amount, String currency, String paymentMethod, String gatewayRef) {
        return null;
    }

    public boolean isHeld() {
        return false;
    }

    public String getCurrency() {
        return null;
    }

    public Payout createPayout(double amount, String currency, double platformFee, double exchangeRate, String status) {
        return null;
    }

    public void setStatus(String status) {
    }

}


