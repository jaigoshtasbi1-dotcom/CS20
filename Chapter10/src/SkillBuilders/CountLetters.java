package SkillBuilders;

import java.util.Scanner;

public class CountLetters 
{

	public static void main(String[] args) 
	{
		Scanner userinput = new Scanner(System.in);
		
		int count = 0;
		String sentence;
		
		System.out.println("Enter a sentence: ");
		sentence = userinput.nextLine();
		
		char[] letters = sentence.toCharArray();
		
		for(int i = 0; i < letters.length; i++)
		{
			if(Character.isLetter(letters[i]))
			{
				count++;
			}
		}
		
		System.out.println("Number of letters: " + count);
		
		userinput.close();
	}

}
