package domain.entities;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;

public class Repository {
    private String repoID;
    private String name;
    private URI url;
    private String hostName;
    private List<Issue> issues;
    private List<RepositoryMaintainer> maintainers;

    public Repository() {
        this.issues = new ArrayList<>();
        this.maintainers = new ArrayList<>();
    }

    public Issue findIssue(int issueNumber) {
        return null;
    }

    public String getRepoInfo() {
        return null;
    }

}

