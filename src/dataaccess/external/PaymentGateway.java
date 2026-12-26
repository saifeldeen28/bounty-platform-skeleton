package dataaccess.external;

public class PaymentGateway {
    public PaymentGateway() {
    }

    public String chargeEscrow(String paymentInfo, double reward, String currency) {
        return null;
    }

    public double getExchangeRate(String escrowCurrency, String preferredCurrency) {
        return 0.0;
    }

    public String transferPayout(String payoutDetails, double convertedAmount, String preferredCurrency) {
        return null;
    }
}
