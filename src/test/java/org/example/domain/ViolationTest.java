package org.example.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ViolationTest {

    @Test
    @DisplayName("Violation 객체를 생성하고 값을 조회한다")
    void createViolation() {
        Violation violation = new Violation(
                "15",
                "METHOD_LENGTH",
                "메소드 길이가 15줄을 초과했습니다",
                "메소드를 분리하세요"
        );

        assertThat(violation.getLineNumber()).isEqualTo("15");
        assertThat(violation.getType()).isEqualTo("METHOD_LENGTH");
        assertThat(violation.getDescription()).isEqualTo("메소드 길이가 15줄을 초과했습니다");
        assertThat(violation.getSuggestion()).isEqualTo("메소드를 분리하세요");
    }
}
