package domain.entities;

import java.net.URI;

public class Issue {
    private String issueNumber;
    private String title;
    private URI url;
    private String issueStatus;
    private Repository repository;

    public Issue() {
    }

    public boolean isOpen() {
        return false;
    }

    public String getSummary() {
        return null;
    }

    public Repository getRepository() {
        return null;
    }

}
