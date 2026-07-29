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
    private Long result;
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

    public Long getResult() {
        return result;
    }

    public void setResult() {
        this.result = findFib(n);
    }

    public void setResult(Long result) {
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
    public Long findFib(Integer n) {
        if ( n <= 1 ) {
            return (long)n;
        } else if (n > 1 && n <= 10) {
            return findFib(n - 1) + findFib(n-2);
        } else {
            return mapFib(n);
        }
        
    }

    public Long mapFib(Integer n) {
        HashMap<Integer, Long> fibMap = new HashMap<>();

        fibMap.put(11, 89L);
        fibMap.put(12, 144L);
        fibMap.put(13, 233L);
        fibMap.put(14, 377L);
        fibMap.put(15, 610L);
        fibMap.put(16, 987L);
        fibMap.put(17, 1597L);
        fibMap.put(18, 2584L);
        fibMap.put(19, 4181L);
        fibMap.put(20, 6765L);
        fibMap.put(21, 10946L);
        fibMap.put(22, 17711L);
        fibMap.put(23, 28657L);
        fibMap.put(24, 46368L);
        fibMap.put(25, 75025L);
        fibMap.put(26, 121393L);
        fibMap.put(27, 196418L);
        fibMap.put(28, 317811L);
        fibMap.put(29, 514229L);
        fibMap.put(30, 832040L);
        fibMap.put(31, 1346269L);
        fibMap.put(32, 2178309L);
        fibMap.put(33, 3524578L);
        fibMap.put(34, 5702887L);
        fibMap.put(35, 9227465L);
        fibMap.put(36, 14930352L);
        fibMap.put(37, 24157817L);
        fibMap.put(38, 39088169L);
        fibMap.put(39, 63245986L);
        fibMap.put(40, 102334155L);
        fibMap.put(41, 165580141L);
        fibMap.put(42, 267914296L);
        fibMap.put(43, 433494437L);
        fibMap.put(44, 701408733L);
        fibMap.put(45, 1134903170L);
        fibMap.put(46, 1836311903L);
        fibMap.put(47, 2971215073L);
        fibMap.put(48, 4807526976L);
        fibMap.put(49, 7778742049L);
        fibMap.put(50, 12586269025L);
        fibMap.put(51, 20365011074L);
        fibMap.put(52, 32951280099L);
        fibMap.put(53, 53316291173L);
        fibMap.put(54, 86267571272L);
        fibMap.put(55, 139583862445L);
        fibMap.put(56, 225851433717L);
        fibMap.put(57, 365435296162L);
        fibMap.put(58, 591286729879L);
        fibMap.put(59, 956722026041L);
        fibMap.put(60, 1548008755920L);
        fibMap.put(61, 2504730781961L);
        fibMap.put(62, 4052739537881L);
        fibMap.put(63, 6557470319842L);
        fibMap.put(64, 10610209857723L);
        fibMap.put(65, 17167680177565L);
        fibMap.put(66, 27777890035288L);
        fibMap.put(67, 44945570212853L);
        fibMap.put(68, 72723460248141L);
        fibMap.put(69, 117669030460994L);
        fibMap.put(70, 190392490709135L);
        fibMap.put(71, 308061521170129L);
        fibMap.put(72, 498454011879264L);
        fibMap.put(73, 806515533049393L);
        fibMap.put(74, 1304969544928657L);
        fibMap.put(75, 2111485077978050L);
        fibMap.put(76, 3416454622906707L);
        fibMap.put(77, 5527939700884757L);
        fibMap.put(78, 8944394323791464L);
        fibMap.put(79, 14472334024676221L);
        fibMap.put(80, 23416728348467685L);
        fibMap.put(81, 37889062373143906L);
        fibMap.put(82, 61305790721611591L);
        fibMap.put(83, 99194853094755497L);
        fibMap.put(84, 160500643816367088L);
        fibMap.put(85, 259695496911122585L);
        fibMap.put(86, 420196140727489673L);
        fibMap.put(87, 679891637638612258L);
        fibMap.put(88, 1100087778366101931L);
        fibMap.put(89, 1779979416004714189L);
        fibMap.put(90, 2880067194370816120L);
        fibMap.put(91, 4660046610375530309L);
        fibMap.put(92, 7540113804746346429L);
        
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
        if ( n >= 0 && n <= 92) {
            return n;
        } else {
            logger.warn("Input is not within the valid range (0-92)");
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