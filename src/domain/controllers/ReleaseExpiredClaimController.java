package domain.controllers;

import dataaccess.daos.BountyDAO;
import dataaccess.daos.ClaimDAO;
import java.time.LocalDateTime;

public class ReleaseExpiredClaimController {
    private ClaimDAO claimDAO;
    private BountyDAO bountyDAO;

    public ReleaseExpiredClaimController() {
    }

    public int releaseExpiredClaims(LocalDateTime currentTime) {
        return 0;
    }
}
