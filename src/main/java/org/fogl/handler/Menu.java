package org.fogl.handler;

import org.fogl.constants.Color;

public class Menu {

    public void welcomeMenu() {
        System.out.println(Color.YELLOW.getColorCode() + "Welcome to FOGL-DEA Checker." + Color.RESET.getColorCode());
    }

    public void printManualInputOrFileLoadMenu() {
        System.out.println(Color.YELLOW.getColorCode() + "(1) Manual input of mathematics calculation.\n(2) Load from file\n(3) End programm" + Color.RESET.getColorCode());
    }

    public void printFormulaInput() {
        System.out.println(Color.YELLOW.getColorCode() + "Please enter a mathematics formula (e.g.: 1+1=2)" + Color.RESET.getColorCode());
    }
}
