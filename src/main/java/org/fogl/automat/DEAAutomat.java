package org.fogl.automat;

import org.fogl.constants.AllowedCategory;
import org.fogl.constants.Color;
import org.fogl.handler.StateMachine;

public class DEAAutomat {

    public static boolean DEA(String input){
        StateMachine matrix = new StateMachine();

        int state = 0;
        boolean resultIsValid = true;
        for (char c : input.toCharArray()) {
            AllowedCategory result = matrix.translateCharacter(c);

            if (result == AllowedCategory.INVALID) {
                resultIsValid = false;
                break;
            }
            state = matrix.findNextState(state, result);
            if (state == -1) {
                resultIsValid = false;
                break;
            }
        }
        /*
        State 8 == Final State
        In der zugrunde liegenden Matrix spiegelt das den 'Z' Zustand / das Ende wieder
         */
        if (resultIsValid && state == 8) {
            System.out.printf("%s[valid]: %s %s\n", Color.GREEN.getColorCode(), input, Color.RESET.getColorCode());
            return true;
        } else {
            System.out.printf("%s[invalid]: %s %s\n", Color.RED.getColorCode(), input, Color.RESET.getColorCode());
            return false;
        }
    }
}
