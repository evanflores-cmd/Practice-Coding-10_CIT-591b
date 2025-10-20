import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.*;  

/**
 * In this assignment, you will implement a simple class called CustomString.  This class represents a more customizable version 
 * of a String, with additional attributes and methods.  
 * For example, the CustomString class has a “reverse” method which returns a new string version of the current string where the 
 * capitalization is reversed (i.e., lowercase to uppercase and uppercase to lowercase) for the alphabetical characters specified 
 * in the given arg.  For CustomString “abc, XYZ; 123.”, calling reverse("bcdxyz@3210.") will return "aBC, xyz; 123.".  
 * 
 * The CustomString class also has a “remove” method which returns a new string version of the current string where the alphabetical 
 * characters specified in the given arg, are removed.  For CustomString "my lucky numbers are 6, 8, and 19.", calling remove("ra6") 
 * will return "my lucky numbes e 6, 8, nd 19.".
 * 
 */
public class CustomString {
	
	//instance variables
	
	/**
	 * Current string.
	 */
	String myString;
	
	/**
	 * Indicates if the current string myString has been set (not null).
	 */
	boolean isSet;
	
	//constructor
	
	/**
	 * Initializes current string myString to null.
	 * Initializes isSet to false.
	 */
	public CustomString() {
		// TODO Implement constructor
		
		//Initialize myString and isSet
		this.myString = myString;
		this.isSet = isSet;
	}

	// methods 
	
    /**
     * Returns the current string.
     * If the current string is null, or has not been set to a value with setString, it should return null.
     * @return current string
     */
	public String getString() {
		// Bool for this.isSet
		if (this.isSet == false) {
			return null;
		}
		else {
			return myString;
		}
	
	}

	/**
     * Sets the value of the current string and sets this.isSet to true.
     * If the given string is null, sets this.isSet to false.
     * @param string value to be set
     */
	public void setString(String string) {
		// Start with the null case
		if (string == null) {
			this.isSet = false;
		}
		else {
			this.myString = string;
			this.isSet = true;
		}
	}

    /**
     * Returns a new string version of the current string where the alphabetical characters specified in the given arg, are removed.
     *   
     * The alphabetical characters to be removed are case insensitive.  
     * All non-alphabetical characters are unaffected.
     * If the current string is null, empty, or has not been set to a value, this method should return an empty string.
     *
     * Example(s):
     * - For a current string "my lucky numbers are 6, 8, and 19.", calling remove("ra6") would return "my lucky numbes e 6, 8, nd 19."
     * - For a current string "my lucky numbers are 6, 8, and 19.", calling remove("6,.") would return "my lucky numbers are 6, 8, and 19."
     * - For a current string "my lucky numbers are 6, 8, and 19.", calling remove("") would return "my lucky numbers are 6, 8, and 19."
     * 
     * Remember: This method builds and returns a new string, and does not directly modify the myString field.
     * 
     * @param arg the string containing the alphabetical characters to be removed from the current string
     * @return new string in which the alphabetical characters specified in the arg are removed
     */
	public String remove(String arg) {
		// Or statement to accomodate the null posibilities 
		if (arg == null || this.isSet == false) {
			return "";
		}
		//Stringbuilder to create empty string to return
		StringBuilder result = new StringBuilder(); 
		//Looping through characters in arg
		for (char c : arg.toCharArray()) { 
				
				// Creates the character array of arg
				final char[] char_to_remove = arg.toCharArray();
				
				//C is to match the letter C, as in leave the numbers unaffecte
				if (Character.isLetter(c)) {
					//append to stringbuilder
					result.append(c); 
				}
			}
			//return result of stringbuilder
		return result.toString();
	}
	
	/**
	 * Returns a new string version of the current string where the capitalization is reversed (i.e., lowercase to uppercase, 
	 * and uppercase to lowercase) for the alphabetical characters specified in the given arg.
	 *   
	 * All non-alphabetical characters are unaffected.
	 * If the current string is null, empty, or has not been set to a value, this method should return an empty string.
	 *
	 * Example(s):
	 * - For a current string "abc, XYZ; 123.", calling reverse("bcdxyz@3210.") would return "aBC, xyz; 123."
	 * - For a current string "abc, XYZ; 123.", calling reverse("6,.") would return "abc, XYZ; 123."
	 * - For a current string "abc, XYZ; 123.", calling reverse("") would return "abc, XYZ; 123."
	 * - For a current string "", calling reverse("") would return ""
	 * 
	 * Remember: This method builds and returns a new string, and does not directly modify the myString field.
	 * 
	 * @param arg the string containing the alphabetical characters to have their capitalization reversed in the current string
	 * @return new string in which the alphabetical characters specified in the arg are reversed
	 */
	public String reverse(String arg) {
		// Initialize a local string
		String currentString = this.myString;
		
		//Null cases 
		if (currentString == null || currentString.isEmpty()) {
			return "";
		}
		
		//New String to build based off of found characters
		StringBuilder newString = new StringBuilder();
		//While loop 
		while (arg != null){
			
			
			//Returns arg as an array of leters and loops
			for (char c : arg.toCharArray()) {
				//If the character C is a letter
				if (Character.isLetter(c)) {
					
					//change methods
					if (Character.isUpperCase(c)) {
						Character.toLowerCase(c);		
					}
					
					else if (Character.isLowerCase(c));
						Character.toUpperCase(c);
					}
				//Appends to the new string
				newString.append(c);
				}
			}
		//Should SHOULD work
		return newString.toString();
		}

    /**
     * Returns a new string version of the current string where all the letters either >= or <= the given char n, are removed.  
     * 
     * The given letter may be a-z or A-Z, inclusive.
     * The letters to be removed are case insensitive.
     *
     * If 'more' is false, all letters less than or equal to n will be removed in the returned string.
     * If 'more' is true, all letters greater than or equal to n will be removed in the returned string.
     *
     * If the current string is null, the method should return an empty string.
     * If n is not a letter (and the current string is not null), the method should return an empty string.
     *
     * Example(s):
     * - For a current string "Hello 90, bye 2", calling filterLetters('h', false) would return "llo 90, y 2"
     * - For a current string "Abcdefg", calling filterLetters('c', false) would return "defg"
     * - For a current string "Hello 90, bye 2", calling filterLetters('h', true) would return "e 90, be 2"
     * - For a current string "Abcdefg", calling filterLetters('c', true) would return "Ab"
     * 
     * Remember: This method builds and returns a new string, and does not directly modify the myString field.
     *
     * @param n char to compare to
     * @param more indicates whether letters <= or >= n will be removed
     * @return new string with letters removed 
     */
	public String filterLetters(char n, boolean more) {
		// TODO Implement method
		
		//Implement a new string
		String currentString = this.myString;
		
		
		//Check if currentstring is valid
		if (currentString == null || currentString.isEmpty()) {
			return "";
		}
		//Uniform the characters of n
		char normalN = Character.toLowerCase(n);
		
		//Need something to append letters to 
		StringBuilder result = new StringBuilder();
		
		//Loop through characters
		for (char c: currentString.toCharArray()) {
			
			//Makes every entry a lowercase entry
			char normalC = Character.toLowerCase(c);
			
			//boolean to set true if the item is to be removed
			boolean toRemove = false;
			
			/**
			 * This will remove letters that are LESS or rather to the RIGHT of the letter  
			 */
			if (more == false) {
				if (normalC < normalN);
				toRemove = true;
			}
			/**
			 * This will remove letters to the RIGHT of the letter chosen (n)
			 */
			else {
				if (normalC > normalN) {
					toRemove = true; 
				}
			}
			//Bool to ensure the characters that need removing are removed
			if (toRemove == true) {
			result.append(c);
			}
		}
		return result.toString();
		}
		
	}
	
			