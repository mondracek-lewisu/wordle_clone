/*
 *  Developer: Matthew Ondracek
 *  Date: 9/10/2025
 * 
 *  Program: Wordle Clone
 */

package wordle_clone;

import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;

public class Main {

	private static final String[] WORDS = {"APPLE", "CHOSE", "DELTA", "KNACK", "PIZZA", "RIVER", "TANGO", "ATLAS"};
	public static final int LETTERS = 5;
	public static final int GUESSES = 6;
	
	public static void main(String[] args) {

		
		
		Scanner sc = new Scanner(System.in);
		String secretWord = WORDS[ThreadLocalRandom.current().nextInt(WORDS.length)];
		//String secretWord = "APPLE";
		//System.out.println(secretWord);
		String guess = "";
		
		for(int i=0;i<GUESSES;i++)
		{
			System.out.print("Enter your guess: ");
			guess = sc.nextLine();
			boolean valid = false;
			for(String word : WORDS)
			{
				if(word.equals(guess.toUpperCase()))
				{
					valid = true;
				}
			}
			while(valid==false)
			{
				System.out.print("Invalid guess. Try again: ");
				guess = sc.nextLine();
				for(String word : WORDS)
				{
					if(word.equals(guess.toUpperCase()))
					{
						valid = true;
					}
				}
			}
			calculateGuess(guess.toUpperCase(),secretWord);
			if(guess.toUpperCase().equals(secretWord))
			{
				break;
			}
			
			
		}
		if(guess.toUpperCase().equals(secretWord))
		{
			System.out.println("Congrats! You guessed the secret word.");
			System.out.println("The secret word was "+secretWord);
		}
		else
		{
			System.out.println("You ran out of guesses!");
			System.out.println("The secret word was "+secretWord);
		}
	}
	
	public static void calculateGuess(String g, String s)
	{
		String result = "";
		for(int i=0;i<LETTERS;i++)
		{
			char gChar = g.charAt(i);
			char sChar = s.charAt(i);
			
			if (gChar == sChar)
			{
				result += "G";
			}
			else if (s.indexOf(gChar)!=-1)
			{
				result += "Y";
			}
			else
			{
				result += "-";
			}
		}
		System.out.println(result);
	}

}