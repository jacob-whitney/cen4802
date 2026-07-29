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

import java.util.HashMap;

public class FibTests {
    Fib fib = new Fib();

    /**
     * Tests that findFib() identifies the correct Fibonacci value for inputs 0-10.
     */
    @Test
    public void testFindFib() {
        HashMap<Integer, Long> expected = new HashMap<>();
        expected.put(0, 0L);
        expected.put(1, 1L);
        expected.put(2, 1L);
        expected.put(3, 2L);
        expected.put(4, 3L);
        expected.put(5, 5L);
        expected.put(6, 8L);
        expected.put(7, 13L);
        expected.put(8, 21L);
        expected.put(9, 34L);
        expected.put(10, 55L);
        expected.put(11, 89L);
        expected.put(40, 102334155L);

        for (Integer key : expected.keySet()) {
            assertEquals(expected.get(key), fib.findFib(key));
        }
    }

    /**
     * Test that mapFib() correctly maps an integer to its Fibonacci value.
     */ 
    @Test
    public void testMapFib() {
        HashMap<Integer, Long> expected = new HashMap<>();
        expected.put(15, 610L);
        expected.put(21, 10946L);
        expected.put(25, 75025L);
        expected.put(28, 317811L);
        expected.put(33, 3524578L);
        expected.put(34, 5702887L);
        expected.put(39, 63245986L);
        expected.put(40, 102334155L);
        for (Integer key : expected.keySet()) {
            assertEquals(expected.get(key), fib.mapFib(key));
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

        n = 93; 
        expected = null;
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