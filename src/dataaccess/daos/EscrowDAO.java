package dataaccess.daos;

import domain.entities.Bounty;
import domain.entities.Escrow;
import domain.entities.Payout;
import java.util.List;

public class EscrowDAO {
    public EscrowDAO() {
    }

    public Bounty loadBountyAndEscrow(String bountyID) {
        return null;
    }

    public boolean savePayoutRelease(Bounty bounty, Escrow escrow, List<Payout> payouts) {
        return false;
    }

    public Escrow findById(String escrowID) {
        return null;
    }

    public boolean update(Escrow escrow) {
        return false;
    }
}
