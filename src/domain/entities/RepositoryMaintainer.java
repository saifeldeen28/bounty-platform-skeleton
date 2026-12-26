package domain.entities;

public class RepositoryMaintainer extends User {
    private String gitAccount;
    private List<Repository> repositories;

    public RepositoryMaintainer() {
        this.repositories = new ArrayList<>();
    }

}

