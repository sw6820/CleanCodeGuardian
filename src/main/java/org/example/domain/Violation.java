package org.example.domain;

public class Violation {
    private final int lineNumber;
    private final String type;
    private final String description;
    private final String suggestion;

    public Violation(int lineNumber, String type, String description, String suggestion) {
        this.lineNumber = lineNumber;
        this.type = type;
        this.description = description;
        this.suggestion = suggestion;
    }

    public int getLineNumber() {
        return lineNumber;
    }

    public String getType() {
        return type;
    }

    public String getDescription() {
        return description;
    }

    public String getSuggestion() {
        return suggestion;
    }
}
