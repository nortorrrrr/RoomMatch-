package model;

public class MatchResult {
    private UserProfile user;
    private double score;

    public MatchResult(UserProfile user, double score) {
        this.user = user;
        this.score = score;
    }

    public UserProfile getUser() {
        return user;
    }

    public double getScore() {
        return score;
    }
}
