package SkillBuilders;

import java.util.Scanner;

public class TestCircle 
{

	public static void main(String[] args) 
	{
		
		Scanner userinput = new Scanner(System.in);
		
		System.out.println("Enter radius of circle 1: ");
		int radius1 = userinput.nextInt();
		
		Circle c1 = new Circle(radius1);
		
		System.out.println("Enter radius of circle 2: ");
		int radius2 = userinput.nextInt();
		
		Circle c2 = new Circle(radius2);
		
		System.out.println( );
		System.out.println("Circle 1:");
		System.out.println(c1);
		System.out.println("Circle has area "+c1.area());
		System.out.println("Circle has circumference "+c1.circumference());
		
		System.out.println( );
		System.out.println("Circle 2:");
		System.out.println(c2);
		System.out.println("Circle has area "+c2.area());
		System.out.println("Circle has circumference "+c2.circumference());
		
		System.out.println( );
		
		if(c1.equals(c2))
		{
			System.out.println("Circle 1 and Circle 2 are equal.");
		}
		else
		{
			System.out.println("Circle 1 and Circle 2 are not equal.");
		}
		
		userinput.close();
	}

}