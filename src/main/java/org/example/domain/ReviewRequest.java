package org.example.domain;

public class ReviewRequest {
    private final String filePath;
    private final String codeContent;

    public ReviewRequest(String filePath, String codeContent) {
        validateFilePath(filePath);
        validateCodeContent(codeContent);
        this.filePath = filePath;
        this.codeContent = codeContent;
    }

    private void validateFilePath(String filePath) {
        if (filePath == null || filePath.isBlank()) {
            throw new IllegalArgumentException("파일 경로는 비어있을 수 없습니다.");
        }
        if (!filePath.endsWith(".java")) {
            throw new IllegalArgumentException("Java 파일만 분석할 수 있습니다.");
        }
    }

    private void validateCodeContent(String codeContent) {
        if (codeContent == null || codeContent.isBlank()) {
            throw new IllegalArgumentException("코드 내용은 비어있을 수 없습니다.");
        }
    }

    public String getFilePath() {
        return filePath;
    }

    public String getCodeContent() {
        return codeContent;
    }
}
