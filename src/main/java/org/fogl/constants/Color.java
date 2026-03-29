package org.fogl.constants;

import lombok.Getter;

public enum Color {
    RED("\u001B[31m"),
    YELLOW("\u001B[33m"),
    GREEN("\u001B[32m"),
    RESET("\u001B[0m");

    private final String colorCode;

    Color(String color) {
        this.colorCode = color;
    }

    public String getColorCode() {
        return this.colorCode;
    }
}
