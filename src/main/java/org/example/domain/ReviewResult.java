package org.example.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ReviewResult {
    private final int score;
    private final List<Violation> violations;

    public ReviewResult(int score, List<Violation> violations) {
        validateScore(score);
        this.score = score;
        this.violations = new ArrayList<>(violations);
    }

    private void validateScore(int score) {
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("점수는 0에서 100 사이여야 합니다.");
        }
    }

    public int getScore() {
        return score;
    }

    public List<Violation> getViolations() {
        return Collections.unmodifiableList(violations);
    }

    public boolean hasViolations() {
        return !violations.isEmpty();
    }

    public int getViolationCount() {
        return violations.size();
    }
}
