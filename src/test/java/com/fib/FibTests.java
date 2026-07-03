/**
 * Tests Fib class and its methods
 * 
 * @author Jacob Whitney
 * @version 1.3
 * @since 1.3 
 */
package com.fib;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FibTests {
    Fib fib = new Fib();

    /**
     * Tests that findFib() identifies the correct Fibonacci value for inputs 0-10.
     */
    @Test
    public void testFindFib() {
        Integer[] expected = {0, 1, 1, 2, 3, 5, 8, 13, 21, 34, 55};
        for (int i = 0; i < expected.length; i++) {
            assertEquals(expected[i], fib.findFib(i));
        }
    }

    /**
     * Test that validateArgs() only accepts an argument array of size one
     */
    @Test
    public void testValidateArgs() {
        String[] arg = {"3"};
        String[] args = {"5", "9"};

        assertFalse(fib.validateArgs(args));
        assertTrue(fib.validateArgs(arg));
    }

    /**
     * Test that validateInput() only accepts a positive integer
     */
    @Test
    public void testValidateInput() {
        String input = "-5";
        Integer expected = null;
        assertEquals(expected, fib.validateInput(input));

        input = "helloworld";
        expected = null;
        assertEquals(expected, fib.validateInput(input));

        input = "10";
        expected = 10;
        assertEquals(expected, fib.validateInput(input));
    }

    /**
     * Test that validateN() does not accept integers less than zero
     */
    @Test
    public void testValidateN() {
        Integer n = -1; 
        Integer expected = null;
        assertEquals(expected, fib.validateN(n));

        n = 0;
        expected = 0;
        assertEquals(expected, fib.validateN(n));
    }

    /**
     * Test that getMainMenu() returns the correct menu string.
     */
    @Test
    public void testGetMainMenu() {
        String expected = "===========================================\n" +
                "              FIBONACCI METHOD\n" +
                "===========================================\n" +
                "Enter an integer to find its value within\n" +
                "the Fibonacci sequence (q to quit)\n" +
                "> ";
                          assertEquals(expected, fib.getMainMenu());
    }

    /**
     * Test that getFibResults() returns the correct result string.
     */
    @Test
    public void testGetFibResults() {
        fib.setN(10);
        fib.setResult();
        
        String expected = "Result: The " + fib.getN() + " place in the sequence is " + 
                          fib.getResult() + "\n";
        
        assertEquals(expected, fib.getFibResults());
    }
}