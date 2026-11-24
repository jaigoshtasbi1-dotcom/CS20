/*

Program: AdditionGame.java          Last Date of this Revision: November 24, 2026

Purpose: An application that asks the user to answer an infinite amount of math questions, 
gives points based on how many guesses it takes to get the answer, and ends the game after 
3 incorrect guesses or if the user enters 999.

*/

package Mastery;

import java.util.Scanner;

public class Exercise8 
{
	//declarations
	private int num1;
	private int num2;
	
	//creates random numbers for the equation
	public void newQuestion()
	{
	    num1 = (int)(Math.random() * 21);
	    num2 = (int)(Math.random() * 21);
	}
	
	//defines colors
	private final static String blue = "\u001B[94m";
	private final static String green = "\u001B[32m";
	private final static String red = "\u001B[31m";
	private final static String reset = "\u001B[0m";
	private final static String yellow = "\u001B[33m";
	
	//method that prints the program rules and description
	public static void description()
	{
		System.out.println(yellow+"Adding game: Add the numbers!"+reset);
		System.out.println(yellow+"Rules: "+reset);
		System.out.println(yellow+"	You have 3 guesses for each addition question."+reset);
		System.out.println(yellow+"	Correct answers on the first guess award 5 points."+reset);
		System.out.println(yellow+"	Correct answers on the second guess award 3 points."+reset);
		System.out.println(yellow+"	Correct answers on the third guess award 1 point."+reset);
		System.out.println(yellow+"	Incorrect answers on the third guess end the game."+reset);
		System.out.println(yellow+"	Program runs infinitely, enter 999 to end the game and see your score."+reset);
	}
	
	//method that creates an equation
	public String equation()
	{
		String equa = (blue+num1+" + "+num2+" = "+reset);
		return equa;
	}
	
	//method that solves the equation
	public int getAnswer()
	{
		int answer = num1+num2;
		return answer;
	}
	
	//main method
	public static void main(String[] args) 
	{
		//creates new scanner object
		Scanner userinput = new Scanner(System.in);
		
		//creates new game object
		Exercise8 game = new Exercise8();
		
		//declaration
		int guess = 0;
		int points = 0;
		
		//prints description method
		Exercise8.description();
		System.out.println();
		
		//Game loop
		while (true)
		{
			guess = -1; //resets guess
			game.newQuestion(); //prints new equation
			System.out.print(game.equation());
			while (guess < 0 && guess != 999) //checks if input is greater than -1 and not equal to 999
			{
			    if (userinput.hasNextInt()) //checks if input is an int
			    {
			        guess = userinput.nextInt(); //assigns input to variable

			        if (guess < 0 && guess != 999) //checks again if input is greater than -1 and not equal to 999
			        {
			        	//Error message if value is not greater than 0 and not equal to 999
			            System.out.println(red + "Invalid input. Enter a valid integer greater than or equal to 0: " + reset);
			        }
			    } 
			    else 
			    {
			    	//Error message if value is not an int
			        System.out.println(red + "Invalid input. Enter a valid integer greater than or equal to 0: " + reset);
			        userinput.next(); //removed invalid input
			    }
			}
			
			//checks if user entered 999 to end the game
			if (guess == 999)
			{
				break;
			}
			
			//Checks if user entered correct answer
			else if (guess == game.getAnswer())
			{
				points += 5; //gives 5 points for correct answer
				continue; //restarts loop
			}
			
			//if user entered the wrong answer
			else if (guess != game.getAnswer())
			{
				//print incorrect message, and asks to try again
				System.out.print(red+"Incorrect guess 1, please try again: "+reset);
				guess = -1; //reset guess
				while (guess < 0 && guess != 999) //checks if input is greater than -1 and not equal to 999
				{
				    if (userinput.hasNextInt()) //checks if input is an int
				    {
				        guess = userinput.nextInt(); //assigns input to variable

				        if (guess < 0 && guess != 999) //checks again if input is greater than -1 and not equal to 999
				        {
				        	//Error message if value is not greater than 0 and not equal to 999
				            System.out.println(red + "Invalid input. Enter a valid integer greater than or equal to 0: " + reset);
				        }
				    } 
				    else 
				    {
				    	//Error message if value is not an int
				        System.out.println(red + "Invalid input. Enter a valid integer greater than or equal to 0: " + reset);
				        userinput.next(); //removed invalid input
				    }
				}
				
				//checks if user entered 999 to end the game
				if (guess == 999)
				{
					break;
				}
				
				//Checks if user entered correct answer
				else if (guess == game.getAnswer())
				{
					points += 3; //gives 3 points for correct answer
					continue; //restarts loop
				}
				
				//if answer is wrong
				else if (guess != game.getAnswer())
				{
					//print incorrect message, and asks to try again
					System.out.print(red+"Incorrect guess 2, please try again: "+reset);
					guess = -1; //resets guess
					while (guess < 0 && guess != 999) //checks if input is greater than -1 and not equal to 999
					{
					    if (userinput.hasNextInt()) //checks if input is an int
					    {
					        guess = userinput.nextInt(); //assigns input to variable

					        if (guess < 0 && guess != 999) //checks again if input is greater than -1 and not equal to 999
					        {
					        	//Error message if value is not greater than 0 and not equal to 999
					            System.out.println(red + "Invalid input. Enter a valid integer greater than or equal to 0: " + reset);
					        }
					    } 
					    else 
					    {
					    	//Error message if value is not an int
					        System.out.println(red + "Invalid input. Enter a valid integer greater than or equal to 0: " + reset);
					        userinput.next(); //removed invalid input
					    }
					}
					
					//checks if user entered 999 to end the game
					if (guess == 999)
					{
						break;
					}
					
					//Checks if user entered correct answer
					else if (guess == game.getAnswer())
					{
						points += 1; //gives 1 points for correct answer
						continue; //restarts loop
					}
					
					//if answer is wrong
					else if (guess != game.getAnswer())
					{
						//prints game over message
						System.out.print(red+"Incorrect guess 3, Game Over."+reset);
						break; //ends the game
					}
				}
			}
		}
		
		System.out.println(green+"Total Score: "+points); //prints final score
		
		//closes scanner object
		userinput.close();
		
		
	}

}

/*
Adding game: Add the numbers
Rules: 
	You have 3 guesses for each addition question.
	Correct answers on the first guess award 5 points.
	Correct answers on the second guess award 3 points.
	Correct answers on the third guess award 1 point.
	Incorrect answers on the third guess end the game.
	Program runs infinitely, enter 999 to end the game and see your score.

3 + 1 = 4
2 + 4 = 6
10 + 15 = a
Invalid input. Enter a valid integer greater than or equal to 0:
25
17 + 8 = 14
Incorrect guess 1, please try again: 12
Incorrect guess 2, please try again: 25
9 + 4 = 999
Total Score: 16
*/