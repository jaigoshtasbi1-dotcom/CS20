/*

Program: CountConsonants          Last Date of this Revision: December 2, 2026

Purpose: An application that prompts the user to enter a sentence, then displays the total number of consonants in that sentence.

*/

package Mastery;

import java.util.Scanner;

public class Exercise9 
{

	public static void main(String[] args) 
	{
		//creates new scanner object
		Scanner userinput = new Scanner(System.in);
		
		//defines colors
		final String blue = "\u001B[94m";
		final String green = "\u001B[32m";
		final String reset = "\u001B[0m";
		final String yellow = "\u001B[33m";
		
		//declaration
		int count = 0;
		String sentence;
		
		//program description
		System.out.println(yellow+"This program determines the number of consonants in a phrase."+reset);
		System.out.println();
		
		//prompts user for a phrase
		System.out.print(blue+"Enter a sentence: "+reset);
		sentence = userinput.nextLine();
		
		//creates array for number of letters
		char[] letters = sentence.toCharArray();
		
		//loop to count number of letters
		for(int i = 0; i < letters.length; i++)
		{
			//checks if character is a letter
			if(Character.isLetter(letters[i]))
			{
				//checks if letter is a consonant
				if(Character.toLowerCase(letters[i]) != 'a'&& Character.toLowerCase(letters[i]) != 'e' && Character.toLowerCase(letters[i]) != 'i' && Character.toLowerCase(letters[i]) != 'o' && Character.toLowerCase(letters[i]) != 'u' && letters[i] != 'y')
				{
					count++; //increases count if letter is a consonant
				}
			}
		}
		
		//prints total number of consonants in the phrase.
		System.out.println();
		System.out.println(green+"There are "+count+" consonants in your phrase."+reset);

		userinput.close();
	}

}

/*
This program determines the number of consonants in a phrase.

Enter a sentence: Hello Mr Abdalla

There are 9 consonants in your phrase.
*/

/*
This program determines the number of consonants in a phrase.

Enter a sentence: I love computer science

There are 11 consonants in your phrase.
*/