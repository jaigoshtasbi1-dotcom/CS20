/*

Program: Exercise8.java          Last Date of this Revision: November 24, 2026

Purpose: An application that asks the user to answer an infinite amount of math questions, 
gives points based on how many guesses it takes to get the answer, and ends the game after 
3 incorrect guesses or if the user enters 999.

*/

package Mastery;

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
	
}