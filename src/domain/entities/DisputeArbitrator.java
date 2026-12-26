package domain.entities;

public class DisputeArbitrator extends User {
    private List<Dispute> disputes;

    public DisputeArbitrator() {
        this.disputes = new ArrayList<>();
    }

}

