package domain.controllers;

import dataaccess.daos.EscrowDAO;
import dataaccess.external.PaymentGateway;

public class ReleaseEscrowPayoutController {
    private EscrowDAO escrowDAO;
    private PaymentGateway paymentGateway;

    public ReleaseEscrowPayoutController() {
    }

    public String releaseEscrowPayout(String bountyID) {
        return null;
    }
}
