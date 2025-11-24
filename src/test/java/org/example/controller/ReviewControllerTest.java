package org.example.controller;

import org.example.service.AiReviewService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.ai.chat.client.ChatClient;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class ReviewControllerTest {

    @Test
    @DisplayName("ReviewController를 생성한다")
    void createReviewController() {
        ChatClient.Builder builder = mock(ChatClient.Builder.class);
        ChatClient chatClient = mock(ChatClient.class);
        when(builder.build()).thenReturn(chatClient);

        AiReviewService aiReviewService = new AiReviewService(builder);
        ReviewController controller = new ReviewController(aiReviewService);

        assertThat(controller).isNotNull();
    }

    @Test
    @DisplayName("파일명을 경로에서 추출한다")
    void extractFileName() {
        String filePath1 = "src/main/java/Test.java";
        String filePath2 = "Test.java";

        int lastSlash = filePath1.lastIndexOf('/');
        String fileName = filePath1.substring(lastSlash + 1);

        assertThat(fileName).isEqualTo("Test.java");
        assertThat(filePath2).isEqualTo("Test.java");
    }
}
