package org.fogl.handler;

import java.util.Scanner;

public class CommandLineParser {

    public int getStartChoice() {
        Scanner sc = new Scanner(System.in);
        String choice = sc.nextLine();
        try {
            return Integer.parseInt(choice);
        } catch (NumberFormatException e) {
            return -1;
        }

    }

    public String getMathematicsInput() {
        Scanner sc = new Scanner(System.in);
        return sc.nextLine();
    }
}
