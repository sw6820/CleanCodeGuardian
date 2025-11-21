package org.example.view;

import java.util.Scanner;

public class InputView {

    private static final String QUIT_COMMAND = "q";
    private final Scanner scanner;

    public InputView() {
        this.scanner = new Scanner(System.in);
    }

    public String readFilePath() {
        System.out.print(">> ");
        String input = scanner.nextLine().trim();
        return input;
    }

    public boolean isQuitCommand(String input) {
        return QUIT_COMMAND.equalsIgnoreCase(input);
    }

    public void close() {
        scanner.close();
    }
}
