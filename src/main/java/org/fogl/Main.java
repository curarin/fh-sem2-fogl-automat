package org.fogl;

import org.fogl.automat.DEAAutomat;
import org.fogl.constants.Color;
import org.fogl.handler.CommandLineParser;
import org.fogl.handler.FileReader;
import org.fogl.handler.InputErrorHandler;
import org.fogl.handler.Menu;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Menu menu = new Menu();
        CommandLineParser parser = new CommandLineParser();
        InputErrorHandler inputErrorHandler = new InputErrorHandler();

        boolean isRunning = true;
        do {
            menu.welcomeMenu();
            menu.printManualInputOrFileLoadMenu();
            int choice = parser.getStartChoice();

            if (choice == 1) {
                menu.printFormulaInput();
                String input = parser.getMathematicsInput();
                String correctedInput = inputErrorHandler.handleInputMessage(input);
                DEAAutomat.DEA(correctedInput);
            } else if (choice == 2) {
                int correctCounter = 0;
                int incorrectCounter = 0;
                FileReader reader = new FileReader();
                ArrayList<String> inputs = reader.readInput("input_dea.txt");
                for (String input : inputs) {
                    String correctedInput = inputErrorHandler.handleInputMessage(input);
                    boolean result = DEAAutomat.DEA(correctedInput);
                    if (result) {
                        correctCounter++;
                    } else {
                        incorrectCounter++;
                    }
                }
                System.out.println(Color.YELLOW.getColorCode() + "\n\n---- DEA STATISTICS ----");
                System.out.println("Correct formulas: " + correctCounter);
                System.out.println("Incorrect formulas: " + incorrectCounter);
                System.out.println("-------------------------\n\n" + Color.RESET.getColorCode());
            } else if (choice == 3) {
                isRunning = false;
            }
        } while (isRunning);
        }
}
