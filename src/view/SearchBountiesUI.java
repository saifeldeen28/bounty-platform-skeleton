package view;

import domain.controllers.SearchBountiesController;

public class SearchBountiesUI {
    private SearchBountiesController controller;

    public SearchBountiesUI() {
    }

    public SearchBountiesUI(SearchBountiesController controller) {
        this.controller = controller;
    }

    public void searchBounties(String language, String skill, String difficulty, double minReward, double maxReward, String developerId) {
    }
}
