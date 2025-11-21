package org.example.view;

import org.example.domain.ReviewResult;
import org.example.domain.Violation;

public class OutputView {

    private static final String SEPARATOR = "===============================================";
    private static final String GREEN = "\033[0;32m";
    private static final String RED = "\033[0;31m";
    private static final String YELLOW = "\033[0;33m";
    private static final String RESET = "\033[0m";

    public void printWelcomeMessage() {
        System.out.println();
        System.out.println("   ______  __                    ______          __");
        System.out.println("  / ____/ / /___  ____ _____    / ____/___  ____/ /__");
        System.out.println(" / /     / / __ \\/ __ `/ __ \\  / /   / __ \\/ __  / _ \\");
        System.out.println("/ /___  / / /_/ / /_/ / / / / / /___/ /_/ / /_/ /  __/");
        System.out.println("\\____/ /_/\\____/\\__,_/_/ /_/  \\____/\\____/\\__,_/\\___/");
        System.out.println("                   Guardian v1.0.0");
        System.out.println();
        System.out.println("[INFO] Clean Code Guardian을 시작합니다.");
        System.out.println("[INFO] 분석할 Java 파일의 경로를 입력해 주세요. (종료: q)");
    }

    public void printAnalyzingMessage(String fileName) {
        System.out.println();
        System.out.println("[분석 중...] 🤖 로컬 모델이 코드를 꼼꼼히 살펴보고 있습니다...");
        System.out.println("(약 5~10초 소요 예상)");
        System.out.println();
    }

    public void printReviewResult(ReviewResult result, String fileName) {
        System.out.println(SEPARATOR);
        System.out.println("[ 분석 결과 ]");
        System.out.println("파일명: " + fileName);
        System.out.println("점수: " + formatScore(result.getScore()) + " / 100");
        System.out.println();

        if (result.hasViolations()) {
            System.out.println("[개선 제안]");
            printViolations(result);
        } else {
            System.out.println(GREEN + "✔ 모든 제약 사항을 준수했습니다!" + RESET);
        }

        System.out.println(SEPARATOR);
        System.out.println();
    }

    private String formatScore(int score) {
        if (score >= 90) {
            return GREEN + score + RESET;
        }
        if (score >= 70) {
            return YELLOW + score + RESET;
        }
        return RED + score + RESET;
    }

    private void printViolations(ReviewResult result) {
        int index = 1;
        for (Violation violation : result.getViolations()) {
            System.out.println("  " + index + ". Line " + violation.getLineNumber() + ": " + violation.getType());
            System.out.println("     - 내용: " + violation.getDescription());
            System.out.println("     - 제안: " + violation.getSuggestion());
            System.out.println();
            index++;
        }
    }

    public void printContinueMessage() {
        System.out.println("[INFO] 계속 분석하시겠습니까? 파일 경로를 입력해 주세요.");
    }

    public void printExitMessage() {
        System.out.println("[INFO] 프로그램을 종료합니다.");
    }

    public void printErrorMessage(String message) {
        System.out.println(RED + "[ERROR] " + message + RESET);
        System.out.println();
    }
}
