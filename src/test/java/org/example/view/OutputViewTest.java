package org.example.view;

import org.example.domain.ReviewResult;
import org.example.domain.Violation;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Collections;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class OutputViewTest {

    @Test
    @DisplayName("환영 메시지를 출력한다")
    void printWelcomeMessage() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));

        OutputView outputView = new OutputView();
        outputView.printWelcomeMessage();

        String result = output.toString();
        assertThat(result).contains("Clean Code Guardian");
        assertThat(result).contains("v1.0.0");

        System.setOut(System.out);
    }

    @Test
    @DisplayName("분석 결과를 출력한다")
    void printReviewResult() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));

        Violation violation = new Violation("10", "INDENT_DEPTH", "indent depth 초과", "중첩 줄이기");
        ReviewResult result = new ReviewResult(85, List.of(violation));

        OutputView outputView = new OutputView();
        outputView.printReviewResult(result, "Test.java");

        String printedOutput = output.toString();
        assertThat(printedOutput).contains("Test.java");
        assertThat(printedOutput).contains("85");
        assertThat(printedOutput).contains("INDENT_DEPTH");

        System.setOut(System.out);
    }

    @Test
    @DisplayName("위반 사항이 없을 때 성공 메시지를 출력한다")
    void printPerfectResult() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));

        ReviewResult result = new ReviewResult(100, Collections.emptyList());

        OutputView outputView = new OutputView();
        outputView.printReviewResult(result, "Perfect.java");

        String printedOutput = output.toString();
        assertThat(printedOutput).contains("100");
        assertThat(printedOutput).contains("모든 제약 사항을 준수");

        System.setOut(System.out);
    }
}
