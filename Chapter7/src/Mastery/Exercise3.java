package Mastery;

import java.util.Scanner;

public class Exercise3 
{

	private int hamburgers;
	private int salads;
	private int fries;
	private int sodas;
	
	//defines colors
	private final static String blue = "\u001B[94m";
	private final static String green = "\u001B[32m";
	private final static String red = "\u001B[31m";
	private final static String reset = "\u001B[0m";
	private final static String yellow = "\u001B[33m";
	
	public static void nutrition()
	{
		System.out.println(yellow+"Each $1.85 hamburger has 9.0g of fat, 33.0g of carbs, and 1.0g of fiber."+reset);
		System.out.println(yellow+"Each $2.00 salad has 1.0g of fat, 11.0g of carbs, and 5.0g of fiber."+reset);
		System.out.println(yellow+"Each $1.30 order of fries has 11.0g of fat, 36.0g of carbs, and 4.0g of fiber."+reset);
		System.out.println(yellow+"Each $0.95 soda has 0.0g of fat, 38.0g of carbs, and 0.0g of fiber."+reset);
	}
	
	public void setburg(int burg)
	{
		hamburgers = burg;
	}
	
	public void setsalad(int salad)
	{
		salads = salad;
	}
	
	public void setfries(int fry)
	{
		fries = fry;
	}
	
	public void setsoda(int soda)
	{
		sodas = soda;
	}
	
	public double foodcost()
	{
		double cost = (hamburgers*1.85)+(salads*2.00)+(fries*1.30)+(sodas*0.95);
		return cost;
	}
	
	public double fat()
	{
		double fat = (hamburgers*9.0)+(salads*1.0)+(fries*11.0)+(sodas*0.0);
		return fat;
	}
	
	public double carbs()
	{
		double carb = (hamburgers*33.0)+(salads*11.0)+(fries*36.0)+(sodas*38.0);
		return carb;
	}
	
	public double fiber()
	{
		double fiber = (hamburgers*1.0)+(salads*5.0)+(fries*4.0)+(sodas*0.0);
		return fiber;
	}
	
	public static void main(String[] args) 
	{
		Scanner userinput = new Scanner(System.in);
		
		int burgs = -1;
		int salad = -1;
		int fry = -1;
		int soda = -1;
		
		Exercise3.nutrition();
		System.out.println();
		
		System.out.println(blue+"Enter number of hamburgers: "+reset);
		while (burgs < 0) //checks if input is greater than -1
		{
		    if (userinput.hasNextInt()) //checks if input is an int
		    {
		        burgs = userinput.nextInt(); //assigns input to variable

		        if (burgs < 0) //checks again if input is greater than -1
		        {
		        	//Error message if value is not greater than -1
		            System.out.print(red + "Invalid input. Enter a valid integer greater than or equal to 0: " + reset);
		        }
		    } 
		    else 
		    {
		    	//Error message if value is not an int
		        System.out.print(red + "Invalid input. Enter a valid integer greater than or equal to 0: " + reset);
		        userinput.next(); //removed invalid input
		    }
		}
		
		System.out.println(blue+"Enter number of salads: "+reset);
		while (salad < 0) //checks if input is greater than -1
		{
		    if (userinput.hasNextInt()) //checks if input is an int
		    {
		        salad = userinput.nextInt(); //assigns input to variable

		        if (salad < 0) //checks again if input is greater than -1
		        {
		        	//Error message if value is not greater than -1
		            System.out.print(red + "Invalid input. Enter a valid integer greater than or equal to 0: " + reset);
		        }
		    } 
		    else 
		    {
		    	//Error message if value is not an int
		        System.out.print(red + "Invalid input. Enter a valid integer greater than or equal to 0: " + reset);
		        userinput.next(); //removed invalid input
		    }
		}
		
		System.out.println(blue+"Enter number of fry orders: "+reset);
		while (fry < 0) //checks if input is greater than -1
		{
		    if (userinput.hasNextInt()) //checks if input is an int
		    {
		        fry = userinput.nextInt(); //assigns input to variable

		        if (fry < 0) //checks again if input is greater than -1
		        {
		        	//Error message if value is not greater than -1
		            System.out.print(red + "Invalid input. Enter a valid integer greater than or equal to 0: " + reset);
		        }
		    } 
		    else 
		    {
		    	//Error message if value is not an int
		        System.out.print(red + "Invalid input. Enter a valid integer greater than or equal to 0: " + reset);
		        userinput.next(); //removed invalid input
		    }
		}
		
		System.out.println(blue+"Enter number of sodas: "+reset);
		while (soda < 0) //checks if input is greater than -1
		{
		    if (userinput.hasNextInt()) //checks if input is an int
		    {
		        soda = userinput.nextInt(); //assigns input to variable

		        if (soda < 0) //checks again if input is greater than -1
		        {
		        	//Error message if value is not greater than -1
		            System.out.print(red + "Invalid input. Enter a valid integer greater than or equal to 0: " + reset);
		        }
		    } 
		    else 
		    {
		    	//Error message if value is not an int
		        System.out.print(red + "Invalid input. Enter a valid integer greater than or equal to 0: " + reset);
		        userinput.next(); //removed invalid input
		    }
		}

	}

}
