package org.fogl.handler;

public class InputErrorHandler {

    public String handleInputMessage(String message) {
        String inputWithoutTrailingSpaces = message.trim();
        String inputWithoutEmptySpaces = inputWithoutTrailingSpaces.replaceAll("\\s", "");
        if (inputWithoutEmptySpaces.isBlank()) {
            return "EMPTY";
        } else {
            return inputWithoutEmptySpaces;
        }
    }
}
