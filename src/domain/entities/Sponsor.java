package domain.entities;

public class Sponsor extends User {
    private String companyName;
    private List<Bounty> bounties;

    public Sponsor() {
        this.bounties = new ArrayList<>();
    }

}

