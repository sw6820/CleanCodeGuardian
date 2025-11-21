package org.example.controller;

import org.example.domain.ReviewRequest;
import org.example.domain.ReviewResult;
import org.example.service.AiReviewService;
import org.example.util.FileLoader;
import org.example.view.InputView;
import org.example.view.OutputView;
import org.springframework.stereotype.Component;

@Component
public class ReviewController {

    private final AiReviewService aiReviewService;
    private final FileLoader fileLoader;
    private final InputView inputView;
    private final OutputView outputView;

    public ReviewController(AiReviewService aiReviewService) {
        this.aiReviewService = aiReviewService;
        this.fileLoader = new FileLoader();
        this.inputView = new InputView();
        this.outputView = new OutputView();
    }

    public void run() {
        outputView.printWelcomeMessage();

        while (true) {
            String filePath = inputView.readFilePath();

            if (inputView.isQuitCommand(filePath)) {
                outputView.printExitMessage();
                break;
            }

            processReview(filePath);
            outputView.printContinueMessage();
        }

        inputView.close();
    }

    private void processReview(String filePath) {
        try {
            String fileName = extractFileName(filePath);
            outputView.printAnalyzingMessage(fileName);

            String code = fileLoader.loadFile(filePath);
            ReviewRequest request = new ReviewRequest(filePath, code);
            ReviewResult result = aiReviewService.analyzeCode(request);

            outputView.printReviewResult(result, fileName);
        } catch (IllegalArgumentException e) {
            outputView.printErrorMessage(e.getMessage());
        } catch (Exception e) {
            outputView.printErrorMessage("예상치 못한 오류가 발생했습니다: " + e.getMessage());
        }
    }

    private String extractFileName(String filePath) {
        int lastSlash = Math.max(filePath.lastIndexOf('/'), filePath.lastIndexOf('\\'));
        return lastSlash >= 0 ? filePath.substring(lastSlash + 1) : filePath;
    }
}
