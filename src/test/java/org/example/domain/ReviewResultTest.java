package org.example.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ReviewResultTest {

    @Test
    @DisplayName("정상적인 점수와 위반 사항으로 ReviewResult를 생성한다")
    void createReviewResult() {
        List<Violation> violations = List.of(
                new Violation("10", "INDENT_DEPTH", "indent depth 초과", "중첩을 줄이세요")
        );

        ReviewResult result = new ReviewResult(85, violations);

        assertThat(result.getScore()).isEqualTo(85);
        assertThat(result.getViolations()).hasSize(1);
        assertThat(result.hasViolations()).isTrue();
        assertThat(result.getViolationCount()).isEqualTo(1);
    }

    @Test
    @DisplayName("점수가 0보다 작으면 예외가 발생한다")
    void scoreCannotBeNegative() {
        assertThatThrownBy(() -> new ReviewResult(-1, Collections.emptyList()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("0에서 100 사이");
    }

    @Test
    @DisplayName("점수가 100보다 크면 예외가 발생한다")
    void scoreCannotExceed100() {
        assertThatThrownBy(() -> new ReviewResult(101, Collections.emptyList()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("0에서 100 사이");
    }

    @Test
    @DisplayName("위반 사항이 없으면 hasViolations는 false를 반환한다")
    void noViolations() {
        ReviewResult result = new ReviewResult(100, Collections.emptyList());

        assertThat(result.hasViolations()).isFalse();
        assertThat(result.getViolationCount()).isZero();
    }

    @Test
    @DisplayName("반환된 위반 사항 목록은 수정할 수 없다")
    void violationsListIsImmutable() {
        ReviewResult result = new ReviewResult(100, Collections.emptyList());
        List<Violation> violations = result.getViolations();

        assertThatThrownBy(() -> violations.add(
                new Violation("1", "TEST", "test", "test")
        )).isInstanceOf(UnsupportedOperationException.class);
    }
}
