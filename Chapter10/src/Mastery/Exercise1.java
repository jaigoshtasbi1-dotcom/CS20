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
		int numbers[] = new int[25];
		int evens[] = new int[25];
		int odds[] = new int[25];
		int eve = 0;
		int odd = 0;
		
		System.out.println(yellow+"This program randomly generates 25 numbers between 0-99, then sorts them into evens and odds"+reset);
		
		for(int g = 0; g<25; g++)
		{
			num = (int)(Math.random() * 100);
			numbers[g] = num;
		}
		
		for(int g = 0; g < 25; g++)
		{
			if(numbers[g] % 2 == 0)
			{
				evens[eve] = numbers[g];
				eve++;
			}
			
			else
			{
				odds[odd] = numbers[g];
				odd++;
			}
		}
		
		System.out.println();
		System.out.print(green+"The even numbers are: ");
		for(int p = 0; p < evens.length; p++)
		{
			System.out.print(evens[p]+", ");
		}
		
		System.out.println();
		System.out.print("The odd numbers are: ");
		for(int p = 0; p < odds.length; p++)
		{
			System.out.print(odds[p]+", ");
		}
		
		System.out.println(reset);

		userinput.close();
	}

}
