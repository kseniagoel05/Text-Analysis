package edu.nyu.cs.assignment4;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

//I downloaded
import java.util.ArrayList;


/**
 * A program to analyze the use of verbal tics in any transcribed text.
 * Complete the functions to perform the tasks indicated in the comments.
 * Refer to the README.md file for additional requirements and helpful hints.
 */
public class TextAnalysis {
    // use this "global"-ish Scanner variable when getting keyboard input from the
    // user within any function; this avoids common problems using several different
    // Scanners within different functions
    public static Scanner scanner = new Scanner(System.in);

    /**
     * The main function is automatically called first in a Java program.
     * This function contains the main logic of the program that makes use of all
     * the other functions to solve the problem.
     * This main function MUST make use of the other functions to perform the tasks
     * those functions are designed for, i.e.:
     * - you must use the getFilepathFromUser() to get the file path to the text
     * file that the user wants to analyze
     * - you must use the getContentsOfFile() function whenever you need to get the
     * contents of the text file
     * - you must use the getTicsFromUser() function whenever you need to get the
     * set of tics the user wants to analyze in the text
     * - you must use the countOccurrences() function whenever you want to count the
     * number of occurrences of a given tic within the text
     * - you must use the calculatePercentage() function whenever you want to
     * calculate the percentage of all tics in the text that a given tic consumes
     * - you must use the calculateTicDensity() function to calculate the proportion
     * of all words in the text that are tic words
     *
     * @param args An array of any command-line arguments.
     */
    public static void main(String[] args) throws Exception {
    	    // Step 1: Get the file path from the user
    	    String filepath = getFilepathFromUser();
    	    
    	    // Step 2: Get the contents of the file
    	    String fullText = getContentsOfFile(filepath);
    	    if (fullText.isEmpty()) {
    	        System.out.println("Exiting program due to empty file content.");
    	        return;
    	    }

    	    // Step 3: Get the tic words from the user
    	    String[] tics = getTicsFromUser();
    	    if (tics.length == 0) {
    	        System.out.println("No valid tic words entered. Exiting program.");
    	        return;
    	    }

    	    // Display analysis start message
    	    System.out.println("\n............................... Analyzing text .................................");

    	    // Step 4: Calculate the total tic count
    	    int totalTics = totalTicCount(tics, fullText);
    	    System.out.printf("\nTotal number of tics: %d%n", totalTics);

    	    // Step 5: Calculate the density of tic words in the text
    	    double ticDensity = calculateTicDensity(tics, fullText);
    	    System.out.printf("Density of tics: %.2f%n", ticDensity);

    	    // Display tic breakdown header
    	    System.out.println("\n............................... Tic breakdown ..................................");

    	    // Step 6: Calculate and display the percentage of each tic in relation to the total tics
    	    for (String tic : tics) {
    	        int ticOccurrences = countOccurrences(tic, fullText);
    	        int ticPercentage = totalTics > 0 ? calculatePercentage(ticOccurrences, totalTics) : 0;
    	        System.out.printf("%-9s / %-19d / %-3d%% of all tics%n", tic, ticOccurrences, ticPercentage);
    	    }
    	}

    
    /**
     * getFilepathFromUser method
     * Asks the user to enter the path to the text file they want to analyze.
     * Hint:
     * - use the "global"-ish Scanner variable scn to get the response from the
     * user, rather than creating a new Scanner variable ithin this function.
     * - do not close the "global"-ish Scanner so that you can use it in other
     * functions
     *
     * @return The file path that the user enters, e.g.
     *         "trump_speech_010621.txt"
     */
    public static String getFilepathFromUser() {
        // complete the getFilepathFromUser function according to the instructions above
        System.out.print("What file would you like to open?\n");
    
        // Read the user's input using the global Scanner variable 'scanner'
        String filepath = scanner.nextLine();
 
        // Return the file path entered by the user
        return filepath;
         // replace this line by the actual return
    }
    /**
     * getContentsOfFile method
     * Opens the specified file and returns the text therein.
     * If the file can't be opened, print out the message,
     * "Oh no... can't find the file!"
     *
     * @param filename The path to a text file containing a speech transcript with
     *                 verbal tics in it.
     * @return The full text in the file as a String.
     */
    public static String getContentsOfFile(String filepath) {
        // the code in this function is given to you as a gift... don't change it.

        String fullText = "";
        // opening up a file may fail if the file is not there, so use try/catch to
        // protect against such errors
        try {
            // try to open the file and extract its contents
            Scanner scn = new Scanner(new File(filepath));
            while (scn.hasNextLine()) {
                String line = scn.nextLine();
                fullText += line + "\n"; // nextLine() removes line breaks, so add them back in
            }
            scn.close(); // be nice and close the Scanner
        } catch (FileNotFoundException e) {
            // in case we fail to open the file, output a friendly message.
            System.out.println("Oh no... can't find the file!");
        }
        return fullText.toLowerCase(); // return the full text
    }
//I added a method that turns a string to an array and cleans the text 

    /**
     * getTicsFromUser method
     * Asks the user to enter a comma-separated list of tics, e.g. "uh,like, um,
     * so", and returns an array containing those tics, e.g. { "uh", "like",
     * "um", "so" }. You don't need to care about the repeated words, just
     * seperate them all.
     * 
     * Hint:
     * - use the "global"-ish Scanner variable scn to get the response from the
     * user, rather than creating a new Scanner variable within this function.
     * - do not close the "global"-ish Scanner so that you can use it in other
     * functions
     * 
     * Notice: Never trust users! The input could have many dummy commas and spaces
     * such as ",,, ,,,, ,,,, , , , , , , ". Return a String array with size = 0
     * when there is no word in the input.
     *
     * @return A String array containing each of the tics to analyze, with any
     *         leading or trailing whitespace removed from each tic.
     */
    public static String[] getTicsFromUser() {
        System.out.print("What words would you like to look for?\n");
        String input = scanner.nextLine();

        // Check if the input contains commas; if not, split by spaces
        String[] rawTics;
        if (input.contains(",")) {
            rawTics = input.split(",");  // Split by commas if they exist
        } else {
            rawTics = input.split("\\s+");  // Otherwise, split by spaces
        }

        // Use ArrayList to store non-empty trimmed tics
        ArrayList<String> ticsArrayList = new ArrayList<>();
        for (String tic : rawTics) {
            tic = tic.trim();  // Remove leading and trailing whitespace
            if (!tic.isEmpty()) {  // Ignore empty strings
                ticsArrayList.add(tic);
            }
        }
        // Convert ArrayList to array and return
        return ticsArrayList.toArray(new String[0]);
    }

    /**
     * countOccurrences method
     * Counts how many times a given string (the needle) occurs within another
     * string (the haystack), ignoring case.
     * 
     * Notice: Please use a for loop to count the token number. And there could
     * be a tricky bug during you implement this function, make sure your code
     * will not get into the for loop when the input is null or "". when the
     * input is "" or null, return 0.
     *
     * @param needle   The String to search for.
     * @param haystack The String within which to search.
     * @return THe number of occurrences of the "needle" String within the
     *         "haystack" String, ignoring case.
     */
    public static int countOccurrences(String needle, String haystack) {
        int count = 0;
        String[] words = StringToArray(haystack);
        for (String word : words) {
            if (needle.equalsIgnoreCase(word)) { // case-insensitive comparison
                count++;
            }
        }
        return count;
    }

    public static String[] StringToArray(String text) {
        // Split by spaces or punctuation, convert to lowercase
       
        String[] words = text.toLowerCase().split("[\\s.,!?;:]+");

        // Filter the words to include only letters and apostrophes
        ArrayList<String> cleanedWordsList = new ArrayList<>();
        
        for (String word : words) {
            // Retain only letters and apostrophes
            word = word.replaceAll("[^a-zA-Z']", "");
            // Add word to the list if it contains letters
            if (!word.isEmpty()) {
                cleanedWordsList.add(word);
            }
        }
        return cleanedWordsList.toArray(new String[0]);
    }



    /**
     * calculatePercentage method
     * Calculates the equivalent percentage from the proportion of one number to
     * another number.
     *
     * @param num1 The number to be converted to a percentage. i.e. the numerator in
     *             the ratio of num1 to num2.
     * @param num2 The overall number out of which the num1 number is taken. i.e.
     *             the denominator in the ratio of num1 to num2.
     * @return The percentage that rum1 represents out of the total of num2, rounded
     *         to the nearest integer.
     */
    public static int calculatePercentage(double num1, double num2) {
        double percentage = (num1 / num2) * 100;
        return (int) Math.round(percentage);
    }
    /**
     * calculateTicDensity method
     * Calculates the "density" of tics in the text. In other words, the proportion
     * of tic words to the total number of words in a text.
     * Hint:
     * - assume that words in the text are separated from one another by any of the
     * following characters: space ( ), line break (\n), tab (\t), period (.), comma
     * (,), question mark (?), or exclamation mark (!)
     * - all Strings have a .split() method which can split by any of a collection
     * of characters given as an argument; This function returns an array of the
     * remaining text that was separated by any of those characters
     * - e.g. "foo-bar;baz.bum".split("[-;.]+") will result in an array with {
     * "foo", "bar", "baz", and "bum" } as the values.
     * 
     * Notice: the input text could be "", which means you might divide by 0. In
     * that case, return 0.0 and print a message "the text is empty! return 0.0".
     * 
     * Also, take care of the case that the input is null.
     *
     * @param tics     An array of tic words to analyze.
     * @param fullText The full text.
     * @return The proportion of the number of tic words present in the text to the
     *         total number of words in the text, as a double.
     */
    public static double calculateTicDensity(String[] tics, String fullText) {
        // Check if fullText is null or empty
        if (fullText == null || fullText.isEmpty()) {
            System.out.println("warning: the text is empty! return 0.0"); // Updated message
            return 0.0;
        }

        // Split the text into words using the specified delimiters
        String[] words = fullText.split("[ \\n\\t.,?!]+");

        if (words.length == 0) {
            System.out.println("The text contains no words! return 0.0.");
            return 0.0;
        }

        // Count the number of tic words in the text
        int ticCount = 0;
        for (String word : words) {
            for (String tic : tics) {
                if (tic.equalsIgnoreCase(word)) { // Case-insensitive comparison
                    ticCount++;
                    break; // Stop checking other tic words for this word
                }
            }
        }

        // Calculate the density as a proportion
        return (double) ticCount / words.length;
    }


    /**
     * totalTicCount method
     * Given a String fullText and a String array tics, compute the total number of
     * tics in fullText.
     * 
     * @param tics
     * @param fullText
     * @return
     */
    public static int totalTicCount(String[] tics, String fullText) {
        int totalCount = 0;
        // Iterate over each tic and count its occurrences in the fullText
        for (String tic : tics) {
            totalCount += countOccurrences(tic, fullText);
        }
        return totalCount;
    }

} // end of class