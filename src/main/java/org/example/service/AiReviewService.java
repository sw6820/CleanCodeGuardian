package org.example.service;

import org.example.domain.ReviewRequest;
import org.example.domain.ReviewResult;
import org.example.domain.Violation;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.converter.BeanOutputConverter;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class AiReviewService {

    private final ChatClient chatClient;
    private final BeanOutputConverter<AiReviewResponse> outputConverter;

    private static final String SYSTEM_PROMPT = """
            당신은 우아한테크코스 프리코스의 코드 리뷰어입니다.
            다음 Java 코드를 분석하고 아래 제약 사항 준수 여부를 검증하세요:

            [제약 사항]
            1. Indent Depth: 최대 2단계까지만 허용
            2. 3항 연산자: 사용 금지 (condition ? a : b)
            3. 메소드 길이: 15줄 이하
            4. 매직 넘버: 상수로 추출
            5. else 예약어: 가능한 사용하지 않고 early return 사용
            6. 예외 처리: IllegalArgumentException 등 적절한 예외 사용

            {format}
            """;

    private static final String USER_PROMPT = """
            파일명: {fileName}

            코드:
            ```java
            {code}
            ```

            위 코드를 분석하여 제약 사항 위반 여부를 알려주세요.
            """;

    public AiReviewService(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
        this.outputConverter = new BeanOutputConverter<>(AiReviewResponse.class);
    }

    public ReviewResult analyzeCode(ReviewRequest request) {
        String response = callAi(request);
        return parseResponse(response);
    }

    private String callAi(ReviewRequest request) {
        String format = outputConverter.getFormat();

        PromptTemplate promptTemplate = new PromptTemplate(SYSTEM_PROMPT + "\n" + USER_PROMPT);
        Prompt prompt = promptTemplate.create(Map.of(
                "format", format,
                "fileName", extractFileName(request.getFilePath()),
                "code", request.getCodeContent()
        ));

        return chatClient.prompt(prompt)
                .call()
                .content();
    }

    private String extractFileName(String filePath) {
        int lastSlash = Math.max(filePath.lastIndexOf('/'), filePath.lastIndexOf('\\'));
        return lastSlash >= 0 ? filePath.substring(lastSlash + 1) : filePath;
    }

    private ReviewResult parseResponse(String response) {
        AiReviewResponse aiResponse = outputConverter.convert(response);
        return new ReviewResult(aiResponse.getScore(), aiResponse.getViolations());
    }

    public static class AiReviewResponse {
        private int score;
        private java.util.List<Violation> violations;

        public int getScore() {
            return score;
        }

        public void setScore(int score) {
            this.score = score;
        }

        public java.util.List<Violation> getViolations() {
            return violations;
        }

        public void setViolations(java.util.List<Violation> violations) {
            this.violations = violations;
        }
    }
}
