package domain.entities;

import java.math.BigDecimal;

public class ClaimShare {
    private BigDecimal sharePercentage;
    private Claim claim;
    private Developer developer;

    public ClaimShare() {
    }

    public double getSharePercentage() {
        return 0.0;
    }

    public Developer getDeveloper() {
        return null;
    }

}

