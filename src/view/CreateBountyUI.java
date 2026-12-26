package view;

import domain.controllers.CreateBountyController;
import java.time.LocalDateTime;

public class CreateBountyUI {
    private CreateBountyController controller;

    public CreateBountyUI() {
    }

    public CreateBountyUI(CreateBountyController controller) {
        this.controller = controller;
    }

    public void selectOpenIssue(String repoID, int issueID) {
    }

    public void enterBountyDetails(double reward, String currency, LocalDateTime deadline, String criteria, String tier, String visibility) {
    }

    public void addInvitedDeveloper(String bountyID, String developerID) {
    }

    public void fundEscrow(String bountyID, String paymentInfo) {
    }
}
