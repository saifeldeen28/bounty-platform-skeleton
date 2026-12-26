package domain.controllers;

import dataaccess.daos.BountyDAO;
import dataaccess.external.PaymentGateway;
import dataaccess.external.RepositoryHost;
import domain.entities.Bounty;
import domain.entities.Repository;
import java.time.LocalDateTime;

public class CreateBountyController {
    private RepositoryHost repositoryHost;
    private BountyDAO bountyDAO;
    private PaymentGateway paymentGateway;
    private Repository repository;
    private Bounty currentBounty;

    public CreateBountyController() {
    }

    public String selectOpenIssue(String repoID, int issueID) {
        return null;
    }

    public String enterBountyDetails(double reward, String currency, LocalDateTime deadline, String criteria, String tier, String visibility) {
        return null;
    }

    public boolean addInvitedDeveloper(String bountyID, String developerID) {
        return false;
    }

    public String fundEscrow(String bountyID, String paymentInfo) {
        return null;
    }
}
