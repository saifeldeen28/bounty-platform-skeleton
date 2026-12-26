package domain.controllers;

import dataaccess.daos.ClaimDAO;
import domain.entities.Claim;
import java.time.LocalDateTime;

public class ClaimWarningController {
    private ClaimDAO claimDAO;

    public ClaimWarningController() {
    }

    public void checkClaimsDueForWarning(LocalDateTime currentTime) {
    }

    public void sendExpirationWarning(Claim claim) {
    }
}
