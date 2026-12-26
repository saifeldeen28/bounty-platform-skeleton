package domain.entities;

public class VerificationResult {
    private LocalDateTime runDate;
    private String buildStatus;
    private BigDecimal testCoverage;
    private Submission submission;
    private List<SimilarityScore> similarityScores;

    public VerificationResult() {
        this.similarityScores = new ArrayList<>();
    }

    public void completeSimilarityCheck(String status) {
        this.buildStatus = status;
    }

}

