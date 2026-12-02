package SkillBuilders;

import java.util.Arrays;
import java.util.Scanner;

public class StudentRoster 
{

	public static void main(String[] args) 
	{
		Scanner userinput = new Scanner(System.in);
		
		int students = 0;
		
		System.out.println("How many student grades are there?: ");
		students = userinput.nextInt();
		
		int[] grades = new int[students];
		
		for(int g = 0; g<students; g++)
		{
			System.out.println("Enter grade "+(g+1)+": ");
			grades[g] = userinput.nextInt();
		}
		
		Arrays.sort(grades);
		
		System.out.println("The grades from lowest to highest are: ");
		
		for(int p = 0; p < grades.length; p++)
		{
			System.out.println(grades[p]);
		}
		
		userinput.close();
	}
	

}
