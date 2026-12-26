package domain.entities;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Bounty {
    private String bountyID;
    private double rewardAmount;
    private String currency;
    private LocalDate deadline;
    private String acceptanceCriteria;
    private String difficultyTier;
    private String programmingLanguage;
    private String requiredSkills;
    private String visibility;
    private String status;
    private LocalDate createdDate;
    private LocalDate publishedDate;
    private Sponsor sponsor;
    private Issue issue;
    private Escrow escrow;
    private List<Claim> claims;

    public Bounty() {
        this.claims = new ArrayList<>();
    }

    public Bounty(Issue issue, double reward, String currency, LocalDateTime deadline, String criteria, String tier, String visibility) {
        this.claims = new ArrayList<>();
    }

    public boolean isAvailable() {
        return "AVAILABLE".equals(status);
    }

    public void reserve() {
        this.status = "RESERVED";
    }

    public void approve() {
        this.status = "PUBLISHED";
    }

    public void reject(String reason) {
        this.status = "REJECTED";
    }

    public boolean addInvitedDeveloper(String developerID) {
        return false;
    }

    public Escrow createEscrow(String paymentMethod, String gatewayRef) {
        return null;
    }

    public void setStatus(String status) {
    }

    public String getSummary() {
        return null;
    }

    public boolean matchesFilter(String language, String skill, String difficulty, double minReward, double maxReward) {
        return false;
    }

    public boolean isVisibleTo(String developerId) {
        return false;
    }

    public double calculatePlatformFee() {
        return 0.0;
    }

    public double calculateNetReward() {
        return 0.0;
    }

    public String getBountyID() {
        return null;
    }

    public String getStatus() {
        return null;
    }

    public void reopen() {
    }

    public Claim getWinningClaim() {
        return null;
    }

    public Escrow getEscrow() {
        return null;
    }

}

