package domain.entities;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Developer extends User {
    private String gitAccount;
    private String country;
    private String payoutDetails;
    private String preferredCurrency;
    private double reputationScore;
    private List<Claim> claims;
    private List<Payout> payouts;
    private List<TaxForm> taxForms;
    private List<Achievement> achievements;
    private List<Commit> commits;

    public Developer() {
        this.claims = new ArrayList<>();
        this.payouts = new ArrayList<>();
        this.taxForms = new ArrayList<>();
        this.achievements = new ArrayList<>();
        this.commits = new ArrayList<>();
    }

    public Developer(String userId, String name, String email, LocalDate joinDate, String gitAccount, String country, String payoutDetails, String preferredCurrency) {
        this();
    }

    public void updateDetails(String name, String gitAccount, String country, String payoutDetails, String preferredCurrency) {
    }

    public int getReputationScore() {
        return 0;
    }

    public List<Achievement> getAchievements() {
        return null;
    }

    public String getContactInfo() {
        return null;
    }

    public String getPayoutDetails() {
        return null;
    }

    public String getPreferredCurrency() {
        return null;
    }

    public boolean requiresTaxHold(double amount) {
        return false;
    }

}

