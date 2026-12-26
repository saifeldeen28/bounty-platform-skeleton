package dataaccess.daos;

import domain.entities.Bounty;
import domain.entities.Deposit;
import domain.entities.Escrow;
import java.util.List;

public class BountyDAO {
    public BountyDAO() {
    }

    public Bounty findById(String bountyID) {
        return null;
    }

    public List<Bounty> findAll() {
        return null;
    }

    public boolean saveBountyWithEscrow(Bounty bounty, Escrow escrow, Deposit deposit) {
        return false;
    }

    public boolean update(Bounty bounty) {
        return false;
    }

    public boolean delete(String bountyID) {
        return false;
    }
}
