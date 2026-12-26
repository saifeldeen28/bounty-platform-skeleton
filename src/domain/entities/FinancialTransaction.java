package domain.entities;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public abstract class FinancialTransaction {
    private String transactionID;
    private BigDecimal amount;
    private String currency;
    private LocalDateTime transactionDate;
    private String gatewayReference;
    private String status;
    private Escrow escrow;

    public FinancialTransaction() {
    }

    public void updateStatus(String status) { this.status = status; }

    public String getTransactionID() {
        return null;
    }

    public String getStatus() {
        return null;
    }

    public void setStatus(String status) {
    }

}

