package domain.entities;

import java.time.LocalDate;

public class Achievement {
    private String title;
    private LocalDate dateEarned;
    private boolean isVerified;
    private Developer developer;

    public Achievement() {
    }

    public boolean isVerified() {
        return false;
    }

    public String getDetails() {
        return null;
    }

}

