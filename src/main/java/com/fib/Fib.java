/**
 * Defines program's interface for user interaction with
 * the Fibonacci Sequence
 * 
 * @author Jacob Whitney
 * @version 1.3
 * @since 1.3 
 */
package com.fib;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.HashMap;
import java.util.Scanner;

public class Fib {
    // Attributes
    private Integer n;
    private Integer result;
    private static final Logger logger = LogManager.getLogger("fib");

    // Constructors
    Fib(String[] args) {
        logger.info("Validating arguments");
        if ( validateArgs(args) ) {
            String input = args[0];
            this.n = validateInput(input);
            if ( this.n == null ) {
                logger.error("Argument entered not a valid integer. Please try again");
                // tbd
                //System.out.println("[ERROR] Argument entered not a valid integer");
                //System.out.println("Please try again.");
            }

            // Begin Fibonacci Sequence
            logger.info("Arguments are valid input");
            setResult();
            System.out.printf(getFibResults());
        } else {
            String errorMsg = """
                    Invalid argument(s)\n\n
                    Get an integer's value in the Fibonacci Sequence"
                    "by passing it as a single argument when running"
                    "the program.\n\n
                    Or run the program without any arguments to run it interactively.
                    """;
            logger.error(errorMsg);
            // tbd
            /*System.out.println("[ERROR] Invalid argument(s)");
            System.out.println();
            System.out.println("Get an integer's value in the Fibonacci Sequence");
            System.out.println("by passing it as a single argument when running");
            System.out.println("the program.");
            System.out.println();
            System.out.println("Or run the program without any arguments to run");
            System.out.println("it interactively.");*/
        }
    }

    Fib() {
        this.n = 0;
        setResult();
    }

    // Getters and Setters
    public Integer getN() {
        return n;
    }

    public void setN(Integer n) {
        this.n = n;
    }

    public Integer getResult() {
        return result;
    }

    public void setResult() {
        this.result = findFib(n);
    }

    public void setResult(Integer result) {
            this.result = result;
    }

    // Processor methods

    /**
     * Manages the bulk of the processing to produce results of the 
     * Fibonacci Sequence.
     */
    public void startFibSequence() {
        logger.info("Starting Fib program interactively");
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.printf(getMainMenu());
            
            while (true) {
                String input = scanner.nextLine();

                // Quit
                if (input.equals("q") || input.equals("Q")) {
                    quit();
                }

                // Validate user input
                this.n = validateInput(input);
                if ( this.n == null ) {
                    logger.error("Input is not a valid integer. Please try again");
                    System.out.printf("> ");
                    continue;
                }

                // Begin Fibonacci Sequence
                setResult();
                System.out.printf(getFibResults());
                System.out.printf("Try another integer (q to quit)\n> ");
            }   
        }
    }

    /**
     * Runs system exit to end the program.
     */
    public void quit() {
        logger.info("Exiting, goodbye...");
        System.exit(0);
    }

    /**
     * Returns the value in the Fibonacci Sequence of the n term parameter.
     * 
     * @param   n   an integer representing a term within the Fibonacci Sequence.
     * @return      n if less than or equal to 1, otherwise add F(n-1) + F(n-2).
     */
    public Integer findFib(Integer n) {
        if ( n <= 1 ) {
            return n;
        } else if (n > 1 && n <= 10) {
            return findFib(n - 1) + findFib(n-2);
        } else {
            return mapFib(n);
        }
        
    }

    public Integer mapFib(Integer n) {
        HashMap<Integer, Integer> fibMap = new HashMap<>();

        fibMap.put(0, 0);
        fibMap.put(1, 1);
        fibMap.put(2, 1);
        fibMap.put(3, 2);
        fibMap.put(4, 3);
        fibMap.put(5, 5);
        fibMap.put(6, 8);
        fibMap.put(7, 1);
        fibMap.put(8, 21);
        fibMap.put(9, 34);
        fibMap.put(10, 55);
        fibMap.put(11, 89);
        fibMap.put(12, 144);
        fibMap.put(13, 233);
        fibMap.put(14, 377);
        fibMap.put(15, 610);
        fibMap.put(16, 987);
        fibMap.put(17, 1597);
        fibMap.put(18, 2584);
        fibMap.put(19, 4181);
        fibMap.put(20, 6765);
        fibMap.put(21, 10946);
        fibMap.put(22, 17711);
        fibMap.put(23, 28657);
        fibMap.put(24, 46368);
        fibMap.put(25, 75025);
        fibMap.put(26, 121393);
        fibMap.put(27, 196418);
        fibMap.put(28, 317811);
        fibMap.put(29, 514229);
        fibMap.put(30, 832040);
        fibMap.put(31, 1346269);
        fibMap.put(32, 2178309);
        fibMap.put(33, 3524578);
        fibMap.put(34, 5702887);
        fibMap.put(35, 9227465);
        fibMap.put(36, 14930352);
        fibMap.put(37, 24157817);
        fibMap.put(38, 39088169);
        fibMap.put(39, 63245986);
        fibMap.put(40, 102334155);
        
        
        return fibMap.get(n);
    }

    // Validation methods
    
    /**
     * Validates user arguments to make sure there is only one argument entered
     * 
     * @param args  array of arguments passed by user when running the command
     * @return      true if there is only one argument, false if there is more than one
     */
    public boolean validateArgs(String[] args) {
        if ( args.length > 1) {
            return false;
        } else {
            return true;
        }
    }

    /**
     * Validates user input to make sure its a valid integer
     * 
     * @param input user input to find integer value in fib sequence
     * @return      user input parsed as an integer or null if input is not valid
     */
    public Integer validateInput(String input) {
        try {
            Integer parse = Integer.parseInt(input);
            n = validateN(parse);
            return n;
        } catch (NumberFormatException e) {
            logger.error(e.getMessage());
            return null;
        }
    }

    /**
     * Checks that passed integer is greater than or equal to zero
     * 
     * @param   n   number to be entered into the Fibonacci Sequence
     * @return      passed integer if it's valid to use in the Fibonacci Sequence, otherwise null
     */
    public Integer validateN(Integer n) {
        if ( n >= 0 && n <= 40) {
            return n;
        } else {
            logger.warn("Input is not within the valid range (0-40)");
            return null;
        }
    }
    
    // Printer methods

    /**
     * Returns the Main Menu to be printed to the terminal.
     * 
     * @return      menu header and instructions in a string.
     */
    public String getMainMenu() {
        return  "===========================================\n" +
                "              FIBONACCI METHOD\n" +
                "===========================================\n" +
                "Enter an integer to find its value within\n" +
                "the Fibonacci sequence (q to quit)\n" +
                "> ";
    }

    /**
     * Returns results of Fibonacci Sequence in easy to read string.
     * 
     * @return      results as a human readable string.
     */
    public String getFibResults() {
        logger.info("(Success!) Fib result found");
        return "Result: The " + n + " place in the sequence is " + 
               result + "\n";
    }


}