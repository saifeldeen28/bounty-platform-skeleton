package domain.entities;

public class ImplementationPlan {
    private String planID;
    private String description;
    private LocalDate submittedDate;
    private String decision;
    private LocalDate decisionDate;
    private Claim claim;

    public ImplementationPlan() {
    }

    public void recordDecision(String decision, String reason) {
        this.decision = decision;
        this.decisionDate = LocalDate.now();
    }

}

