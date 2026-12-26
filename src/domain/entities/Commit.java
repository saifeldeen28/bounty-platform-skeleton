package domain.entities;

public class Commit {
    private String commitHash;
    private String message;
    private LocalDateTime commitDate;
    private Submission submission;
    private Developer author;

    public Commit() {
    }

}

