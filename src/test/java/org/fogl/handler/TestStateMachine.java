package org.fogl.handler;

import org.fogl.constants.AllowedCategory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestStateMachine {
    StateMachine stateMachine;

    @BeforeEach
    public void setUpStateMachine() {
        this.stateMachine = new StateMachine();
    }

    /**
     * Hier testen wir, dass die von uns definierten Happy-Path-Characters auch als solche erkannt werden
     */
    @Test
    public void testHappyPathCharacterTranslation() {
        ArrayList<Character> operatorsToBeTested = new ArrayList<>(List.of(
                '+', '-', '/', '*'
        ));
        ArrayList<Character> numbersToBeTested = new ArrayList<>(List.of(
                '1', '2', '3', '4', '5', '6', '7', '8', '9', '0'
        ));

        for (Character operator : operatorsToBeTested) {
            assertEquals(AllowedCategory.OPERATOR, this.stateMachine.translateCharacter(operator));
        }

        for (Character number : numbersToBeTested) {
            assertEquals(AllowedCategory.NUMBER, this.stateMachine.translateCharacter(number));
        }

        assertEquals(AllowedCategory.EQUAL_SIGN, this.stateMachine.translateCharacter('='));
        assertEquals(AllowedCategory.CLOSING_BRACKET, this.stateMachine.translateCharacter(')'));
        assertEquals(AllowedCategory.OPENING_BRACKET, this.stateMachine.translateCharacter('('));
    }

    /**
     * Hier testen wir, dass inkorrekte Zeichen ein "INVALID" zurückgeben
     */
    @Test
    public void testInvalidCharacterTranslation() {
        ArrayList<Character> operatorsToBeTested = new ArrayList<>(List.of(
                ' ', 'ö', 'A', '#', '"', '@', '!', ';', '?', '^', '.'
        ));
        for (Character invalidChar : operatorsToBeTested) {
            assertEquals(AllowedCategory.INVALID, this.stateMachine.translateCharacter(invalidChar));
        }
    }

    /**
     * Hier testen wir den Start Zustand des fix definierten Automaten - wir definieren den Start-State Index als 0,
     * sowie auf Basis der Grafik definieren wir zwei erlaubte Produktionsregeln -> NUMBERS & OPENING_BRACKET
     * Wir erwarten daher bei NUMBERS einen Return 1 ("A"), bei OPENING_BRACKET einen Return 3 ("C")
     */
    @Test
    public void testStartStatePathPossibilitiesTransitions() {
        assertEquals(1, this.stateMachine.findNextState(0, AllowedCategory.NUMBER));
        assertEquals(3, this.stateMachine.findNextState(0, AllowedCategory.OPENING_BRACKET));
    }

    /**
     * Wir testen den Zielzustand - laut Matrix Definition muss hier also eine 8 retourniert werden.
     * In den Zielzustand geraten wir entweder vom Zustand "B" (Index 2), oder Zustand "Z" (Index 8).
     */
    @Test
    public void testEndStatePathPossibilitiesTransitions() {
        assertEquals(8, this.stateMachine.findNextState(2, AllowedCategory.NUMBER));
        assertEquals(8, this.stateMachine.findNextState(8, AllowedCategory.NUMBER));
    }

    /**
     * Jetzt testen wir noch (ums nicht ausufern zu lassen), ob wir auch bei inkorrekten Matches den
     * korrekten Return-Value (-1) erhalten - dies signalisiert, dass es an jenem Zustand mit dem gefundenen
     * Character keinen Weg gibt.
     */
    @Test
    public void testNoPathAvailableReturnValue() {
        // Im Startzustand können wir nicht mit einer ) weiter voranschreiten.
        assertEquals(-1, this.stateMachine.findNextState(0, AllowedCategory.CLOSING_BRACKET));
        // Im Zustand "E" kommen wir nur mit NUMBERS weiter, alles andere failed
        assertEquals(6, this.stateMachine.findNextState(5, AllowedCategory.NUMBER));
        assertEquals(-1, this.stateMachine.findNextState(5, AllowedCategory.CLOSING_BRACKET));
        assertEquals(-1, this.stateMachine.findNextState(5, AllowedCategory.OPERATOR));
        assertEquals(-1, this.stateMachine.findNextState(5, AllowedCategory.OPENING_BRACKET));
    }
}
