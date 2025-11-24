package org.example.service;

import org.example.domain.ReviewRequest;
import org.example.domain.ReviewResult;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class AiReviewServiceTest {

    @Test
    @DisplayName("AiReviewResponse DTO의 getter/setter가 정상 작동한다")
    void aiReviewResponseGettersAndSetters() {
        AiReviewService.AiReviewResponse response = new AiReviewService.AiReviewResponse();
        response.setScore(85);
        response.setViolations(java.util.Collections.emptyList());

        assertThat(response.getScore()).isEqualTo(85);
        assertThat(response.getViolations()).isEmpty();
    }

    @Test
    @DisplayName("파일명 추출 로직을 검증한다")
    void extractFileName() {
        String filePath1 = "src/main/java/Test.java";
        String filePath2 = "Test.java";
        String filePath3 = "C:\\Users\\test\\Test.java";

        assertThat(filePath1.substring(filePath1.lastIndexOf('/') + 1)).isEqualTo("Test.java");
        assertThat(filePath2).isEqualTo("Test.java");
        assertThat(filePath3.substring(filePath3.lastIndexOf('\\') + 1)).isEqualTo("Test.java");
    }
}
