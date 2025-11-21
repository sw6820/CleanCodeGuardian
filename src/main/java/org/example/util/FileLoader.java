package org.example.util;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class FileLoader {

    public String loadFile(String filePath) {
        validateFilePath(filePath);
        Path path = Paths.get(filePath);
        validateFileExists(path);
        return readFileContent(path);
    }

    private void validateFilePath(String filePath) {
        if (filePath == null || filePath.isBlank()) {
            throw new IllegalArgumentException("파일 경로가 비어있습니다.");
        }
    }

    private void validateFileExists(Path path) {
        if (!Files.exists(path)) {
            throw new IllegalArgumentException("파일을 찾을 수 없습니다: " + path);
        }
        if (!Files.isRegularFile(path)) {
            throw new IllegalArgumentException("디렉토리는 분석할 수 없습니다: " + path);
        }
        if (!Files.isReadable(path)) {
            throw new IllegalArgumentException("파일을 읽을 수 없습니다: " + path);
        }
    }

    private String readFileContent(Path path) {
        try {
            return Files.readString(path, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new RuntimeException("파일 읽기 중 오류가 발생했습니다: " + e.getMessage(), e);
        }
    }
}
