package domain.entities;

public class Dispute {
    private String disputeID;
    private String objectionReason;
    private LocalDate filedDate;
    private String status;
    private String ruling;
    private LocalDate rulingDate;
    private Submission submission;
    private DisputeArbitrator arbitrator;

    public Dispute() {
    }

}

