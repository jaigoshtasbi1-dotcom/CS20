package SkillBuilders;

import java.util.Scanner;

public class TestRectangle 
{

	public static void main(String[] args) 
	{
		Scanner userinput = new Scanner(System.in);
		
		System.out.println("Enter rectangle 1 length: ");
		int length = userinput.nextInt();
		
		System.out.println("Enter rectangle 1 width: ");
		int width = userinput.nextInt();
		
		Rectangle r1 = new Rectangle(length, width);
		
		System.out.println("");
		
		System.out.println("Enter rectangle 2 length: ");
		int length2 = userinput.nextInt();
		
		System.out.println("Enter rectangle 2 width: ");
		int width2 = userinput.nextInt();
		
		Rectangle r2 = new Rectangle(length2, width2);
		
		System.out.println("");
		System.out.println(Rectangle.areaformula());
		System.out.println("");
		System.out.println("Rectangle 1:");
		System.out.println(r1.getDimensions());
		System.out.println("Rectangle has area "+r1.area());
		System.out.println("");
		System.out.println("Rectangle 2:");
		System.out.println(r2.getDimensions());
		System.out.println("Rectangle has area "+r2.area());
		
		System.out.println( );
				
		if(r1.equals(r2))
		{
			System.out.println("Rectangle 1 and Rectangle 2 are equal.");
		}
		else
		{
			System.out.println("Rectangle 1 and Rectangle 2 are not equal.");
		}
		
		userinput.close();
	}

}
