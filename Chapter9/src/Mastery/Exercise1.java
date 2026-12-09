/*

Program: EvensAndOdds          Last Date of this Revision: December 2, 2026

Purpose: An application that randomly generates 25 integers between 0-99, then arranges them into evens and odds and displays them.

*/

package Mastery;

import java.util.Scanner;

public class Exercise1 
{

	public static void main(String[] args) 
	{
		//creates new scanner object
		Scanner userinput = new Scanner(System.in);
		
		//defines colors
		final String green = "\u001B[32m";
		final String reset = "\u001B[0m";
		final String yellow = "\u001B[33m";
		
		//declaration
		int num = 0;
		int numbers[] = new int[25]; //array
		int evens[] = new int[25]; //array
		int odds[] = new int[25]; //array
		int eve = 0;
		int odd = 0;
		
		//program description
		System.out.println(yellow+"This program randomly generates 25 numbers between 0-99, then sorts them into evens and odds"+reset);
		
		//loop to randomly generate 25 numbers between 0-99
		for(int g = 0; g<25; g++)
		{
			num = (int)(Math.random() * 100);
			numbers[g] = num;
		}
		
		//loop to calculate evens and odds
		for(int g = 0; g < 25; g++)
		{
			//stores number in evens array if it is even
			if(numbers[g] % 2 == 0)
			{
				evens[eve] = numbers[g];
				eve++;
			}
			
			//stores number in odds array if it is odd
			else
			{
				odds[odd] = numbers[g];
				odd++;
			}
		}
		
		//prints all even numbers
		System.out.println();
		System.out.print(green+"The even numbers are: ");
		for(int p = 0; p < eve; p++)
		{
			System.out.print(evens[p]+", ");
		}
		
		//prints all odd numbers
		System.out.println();
		System.out.print("The odd numbers are: ");
		for(int p = 0; p < odd; p++)
		{
			System.out.print(odds[p]+", ");
		}
		
		System.out.println(reset); //resets color

		//closes scanner object
		userinput.close();
	}

}

/*
This program randomly generates 25 numbers between 0-99, then sorts them into evens and odds

The even numbers are: 40, 26, 86, 90, 58, 2, 18, 54, 88, 14, 0, 36, 72, 
The odd numbers are: 27, 79, 63, 51, 99, 19, 49, 67, 11, 83, 79, 7, 
*/

/*
This program randomly generates 25 numbers between 0-99, then sorts them into evens and odds

The even numbers are: 90, 8, 72, 16, 46, 58, 92, 44, 32, 2, 52, 
The odd numbers are: 33, 63, 97, 1, 75, 49, 3, 29, 27, 69, 1, 41, 75, 43, 
*/