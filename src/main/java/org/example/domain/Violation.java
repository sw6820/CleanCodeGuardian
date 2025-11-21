package org.example.domain;

public class Violation {
    private int lineNumber;
    private String type;
    private String description;
    private String suggestion;

    public Violation() {
    }

    public Violation(int lineNumber, String type, String description, String suggestion) {
        this.lineNumber = lineNumber;
        this.type = type;
        this.description = description;
        this.suggestion = suggestion;
    }

    public int getLineNumber() {
        return lineNumber;
    }

    public void setLineNumber(int lineNumber) {
        this.lineNumber = lineNumber;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getSuggestion() {
        return suggestion;
    }

    public void setSuggestion(String suggestion) {
        this.suggestion = suggestion;
    }
}
