package org.example.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ReviewRequestTest {

    @Test
    @DisplayName("정상적인 파일 경로와 코드로 ReviewRequest를 생성한다")
    void createReviewRequest() {
        String filePath = "src/main/java/Test.java";
        String code = "public class Test {}";

        ReviewRequest request = new ReviewRequest(filePath, code);

        assertThat(request.getFilePath()).isEqualTo(filePath);
        assertThat(request.getCodeContent()).isEqualTo(code);
    }

    @Test
    @DisplayName("파일 경로가 null이면 예외가 발생한다")
    void filePathCannotBeNull() {
        assertThatThrownBy(() -> new ReviewRequest(null, "code"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("비어있을 수 없습니다");
    }

    @Test
    @DisplayName("파일 경로가 빈 문자열이면 예외가 발생한다")
    void filePathCannotBeEmpty() {
        assertThatThrownBy(() -> new ReviewRequest("", "code"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("비어있을 수 없습니다");
    }

    @Test
    @DisplayName("Java 파일이 아니면 예외가 발생한다")
    void filePathMustBeJavaFile() {
        assertThatThrownBy(() -> new ReviewRequest("test.txt", "code"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Java 파일만");
    }

    @Test
    @DisplayName("코드 내용이 null이면 예외가 발생한다")
    void codeContentCannotBeNull() {
        assertThatThrownBy(() -> new ReviewRequest("Test.java", null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("비어있을 수 없습니다");
    }

    @Test
    @DisplayName("코드 내용이 빈 문자열이면 예외가 발생한다")
    void codeContentCannotBeEmpty() {
        assertThatThrownBy(() -> new ReviewRequest("Test.java", "   "))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("비어있을 수 없습니다");
    }
}
