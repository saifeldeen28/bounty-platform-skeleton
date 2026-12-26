package domain.entities;

public class Refund extends FinancialTransaction {
    private String refundReason;
    private BigDecimal retainedFee;

    public Refund() {
    }

}

