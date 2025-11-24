package org.example.util;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class FileLoaderTest {

    private FileLoader fileLoader;

    @BeforeEach
    void setUp() {
        fileLoader = new FileLoader();
    }

    @Test
    @DisplayName("파일 내용을 정상적으로 읽어온다")
    void loadFile(@TempDir Path tempDir) throws IOException {
        Path testFile = tempDir.resolve("Test.java");
        String content = "public class Test {}";
        Files.writeString(testFile, content);

        String result = fileLoader.loadFile(testFile.toString());

        assertThat(result).isEqualTo(content);
    }

    @Test
    @DisplayName("파일 경로가 null이면 예외가 발생한다")
    void filePathCannotBeNull() {
        assertThatThrownBy(() -> fileLoader.loadFile(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("비어있습니다");
    }

    @Test
    @DisplayName("파일 경로가 빈 문자열이면 예외가 발생한다")
    void filePathCannotBeEmpty() {
        assertThatThrownBy(() -> fileLoader.loadFile("   "))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("비어있습니다");
    }

    @Test
    @DisplayName("존재하지 않는 파일이면 예외가 발생한다")
    void fileNotFound() {
        assertThatThrownBy(() -> fileLoader.loadFile("nonexistent.java"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("찾을 수 없습니다");
    }

    @Test
    @DisplayName("디렉토리는 읽을 수 없다")
    void cannotReadDirectory(@TempDir Path tempDir) {
        assertThatThrownBy(() -> fileLoader.loadFile(tempDir.toString()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("디렉토리는 분석할 수 없습니다");
    }

    @Test
    @DisplayName("UTF-8 인코딩으로 파일을 읽는다")
    void readsUtf8Encoding(@TempDir Path tempDir) throws IOException {
        Path testFile = tempDir.resolve("Korean.java");
        String content = "// 한글 주석\npublic class Korean {}";
        Files.writeString(testFile, content);

        String result = fileLoader.loadFile(testFile.toString());

        assertThat(result).contains("한글");
    }
}
