package domain.entities;

import java.net.URI;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Submission {
    private String submissionID;
    private URI prURL;
    private LocalDateTime submittedDate;
    private String changeSummary;
    private boolean aiUsed;
    private String aiToolsDeclared;
    private String status;
    private LocalDate mergeDate;
    private boolean isWinner;
    private Claim claim;
    private List<Commit> commits;
    private List<VerificationResult> verificationResults;
    private Dispute dispute;

    public Submission() {
        this.commits = new ArrayList<>();
        this.verificationResults = new ArrayList<>();
    }

    public void updateFromPush(PullRequestData data) {
        this.prURL = data.prURL();
         this.submittedDate = LocalDateTime.now();
    }

    public void updateVerificationStatus(String status) {
        this.status = status;
    }

    public void markReadyForReview() {
        this.status = "READY_FOR_REVIEW";
    }

    public String getSubmissionID() {
        return null;
    }

    public String getStatus() {
        return null;
    }

    public boolean isWinner() {
        return false;
    }

}

