package org.fogl.handler;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestInputErrorHandler {
    InputErrorHandler inputErrorHandler;

    @BeforeEach
    public void setUpTestInputErrorHandler() {
        inputErrorHandler = new InputErrorHandler();
    }

    @Test
    public void testInputWithEmptySpaces() {
        assertEquals("a+b=1233", this.inputErrorHandler.handleInputMessage("a + b = 1233"));
    }

    /**
     * Wir retournen hier "EMPTY" - wohlwissend, dass es downstream failed, da dies kein erlaubter Path ist.
     * Nicht die elegante Art das zu lösen, soll aber auch nirgendwo in produktiv laufen.
     */
    @Test
    public void testInputEmptyMessage() {
        assertEquals("EMPTY", this.inputErrorHandler.handleInputMessage(""));
    }

    @Test
    public void testTrailingSpacesAreRemoved() {
        assertEquals("1+1=3", this.inputErrorHandler.handleInputMessage(" 1+1=3     "));
    }
}
