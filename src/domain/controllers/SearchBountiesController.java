package domain.controllers;

import dataaccess.daos.BountyDAO;
import domain.entities.Bounty;
import java.util.List;

public class SearchBountiesController {
    private BountyDAO bountyDAO;

    public SearchBountiesController() {
    }

    public List<Bounty> searchBounties(String language, String skill, String difficulty, double minReward, double maxReward, String developerId) {
        return null;
    }
}
