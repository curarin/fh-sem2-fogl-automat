package org.fogl.handler;
import org.fogl.constants.AllowedCategory;

import java.util.List;

public class StateMachine {
    public AllowedCategory[][] matrix;
    private static final List<Character> allowedOperators = List.of('+', '-', '*', '/');
    private static final List<Character> allowedNumbers = List.of('0', '1', '2', '3', '4', '5', '6', '7', '8', '9');

    public StateMachine() {
        this.matrix = new AllowedCategory[][]{
                //        S     A       B       C       D       E       F       G       Z
                /* S */ {null, AllowedCategory.NUMBER,null, AllowedCategory.OPENING_BRACKET,null,null,null,null,null},
                /* A */ {AllowedCategory.OPERATOR, AllowedCategory.NUMBER, AllowedCategory.EQUAL_SIGN,null,null,null,null,null,null},
                /* B */ {null,null,null,null,null,null,null,null, AllowedCategory.NUMBER},
                /* C */ {null,null,null,null, AllowedCategory.NUMBER,null,null,null,null},
                /* D */ {null,null,null,null, AllowedCategory.NUMBER, AllowedCategory.OPERATOR,null, AllowedCategory.CLOSING_BRACKET,null},
                /* E */ {null,null,null,null,null,null, AllowedCategory.NUMBER,null,null},
                /* F */ {null,null,null, AllowedCategory.OPERATOR,null,null, AllowedCategory.NUMBER, AllowedCategory.CLOSING_BRACKET,null},
                /* G */ {AllowedCategory.OPERATOR,null, AllowedCategory.EQUAL_SIGN,null,null,null,null,null,null},
                /* Z */ {null,null,null,null,null,null,null,null, AllowedCategory.NUMBER}
        };
    }

    public AllowedCategory translateCharacter(char c) {
        if (allowedOperators.contains(c)) {
            return AllowedCategory.OPERATOR;
        } else if (allowedNumbers.contains(c)) {
            return AllowedCategory.NUMBER;
        } else if (c == '=') {
            return AllowedCategory.EQUAL_SIGN;
        } else if (c == ')') {
            return AllowedCategory.CLOSING_BRACKET;
        } else if (c == '(') {
            return AllowedCategory.OPENING_BRACKET;
        }
        return AllowedCategory.INVALID;
    }

    public int findNextState(int currentStateIndex, AllowedCategory category) {
        AllowedCategory[] row = matrix[currentStateIndex];

        for (int col = 0; col < row.length; col++) {
            if (row[col] == category) {
                return col; // Das ist der Index vom Match der Kategorie -> und damit springen wir fürs nächste Mal dort hin und machen dort weiter.
            }
        }
        return -1; // Für den Ausgangsstate gibts keinen weiterführenden State -> daher geben wir hier einen Default Error zurück
    }
}