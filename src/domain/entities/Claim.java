package domain.entities;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Claim {
    private String claimID;
    private LocalDateTime claimDate;
    private String lockType;
    private LocalDateTime lockStartDate;
    private LocalDateTime lockExpiryDate;
    private String status;
    private Bounty bounty;
    private List<Developer> developers;
    private List<ClaimShare> shares;
    private ImplementationPlan implementationPlan;
    private List<Submission> submissions;

    public Claim() {
        this.developers = new ArrayList<>();
        this.shares = new ArrayList<>();
        this.submissions = new ArrayList<>();
    }

    public boolean isActive() {
        return "ACTIVE".equals(status) || "PROVISIONAL".equals(status);
    }

    public void startExclusiveLock(LocalDateTime expiry) {
        this.lockType = "EXCLUSIVE";
        this.lockStartDate = LocalDateTime.now();
        this.lockExpiryDate = expiry;
         this.status = "ACTIVE";
    }

    public void release() {
        this.status = "RELEASED";
    }

    public boolean isDueForWarning(LocalDateTime currentTime) {
        return false;
    }

    public List<Developer> getClaimants() {
        return null;
    }

    public Duration getTimeRemaining(LocalDateTime currentTime) {
        return null;
    }

    public boolean isExpired(LocalDateTime currentTime) {
        return false;
    }

    public boolean hasLinkedSubmission() {
        return false;
    }

    public void markExpired() {
    }

    public boolean hasWinningSubmission() {
        return false;
    }

    public List<ClaimShare> getClaimShares() {
        return null;
    }

}

