/*

Program: LunchOrder.java          Last Date of this Revision: November 23, 2026

Purpose: An application that allows the user to order burgers, salads, fries, and sodas, then displays total cost and nutrition.

*/

package Mastery;

import java.util.Scanner;

public class Exercise3 
{
	//declaration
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
	
	//method to display prices, and nutrition facts
	public static void nutrition()
	{
		System.out.println(yellow+"Each $1.85 hamburger has 9.0g of fat, 33.0g of carbs, and 1.0g of fiber."+reset);
		System.out.println(yellow+"Each $2.00 salad has 1.0g of fat, 11.0g of carbs, and 5.0g of fiber."+reset);
		System.out.println(yellow+"Each $1.30 order of fries has 11.0g of fat, 36.0g of carbs, and 4.0g of fiber."+reset);
		System.out.println(yellow+"Each $0.95 soda has 0.0g of fat, 38.0g of carbs, and 0.0g of fiber."+reset);
	}
	
	//method to store number of hamburgers
	public void setburg(int burg)
	{
		hamburgers = burg;
	}
	
	//method to store number of salads
	public void setsalad(int salad)
	{
		salads = salad;
	}
	
	//method to store number of fries
	public void setfries(int fry)
	{
		fries = fry;
	}
	
	//method to store number of soda
	public void setsoda(int soda)
	{
		sodas = soda;
	}
	
	//method to calculate total food cost
	public double foodcost()
	{
		double cost = (hamburgers*1.85)+(salads*2.00)+(fries*1.30)+(sodas*0.95);
		return cost;
	}
	
	//method to calculate total fat
	public double fat()
	{
		double fat = (hamburgers*9.0)+(salads*1.0)+(fries*11.0)+(sodas*0.0);
		return fat;
	}
	
	//method to calculate total carbs
	public double carbs()
	{
		double carb = (hamburgers*33.0)+(salads*11.0)+(fries*36.0)+(sodas*38.0);
		return carb;
	}
	
	//method to calculate total fiber
	public double fiber()
	{
		double fiber = (hamburgers*1.0)+(salads*5.0)+(fries*4.0)+(sodas*0.0);
		return fiber;
	}
	
	//main method
	public static void main(String[] args) 
	{
		//creates new scanner object
		Scanner userinput = new Scanner(System.in);
		
		//declaration
		int burgs = -1;
		int salad = -1;
		int fry = -1;
		int soda = -1;
		
		//displays nutrition method
		Exercise3.nutrition();
		System.out.println();
		
		//prompts user for number of hamburgers
		System.out.println(blue+"Enter number of hamburgers: "+reset);
		while (burgs < 0) //checks if input is greater than -1
		{
		    if (userinput.hasNextInt()) //checks if input is an int
		    {
		        burgs = userinput.nextInt(); //assigns input to variable

		        if (burgs < 0) //checks again if input is greater than -1
		        {
		        	//Error message if value is not greater than -1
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
		
		//prompts user for number of salads
		System.out.println(blue+"Enter number of salads: "+reset);
		while (salad < 0) //checks if input is greater than -1
		{
		    if (userinput.hasNextInt()) //checks if input is an int
		    {
		        salad = userinput.nextInt(); //assigns input to variable

		        if (salad < 0) //checks again if input is greater than -1
		        {
		        	//Error message if value is not greater than -1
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
		
		//prompts user for number of fry orders
		System.out.println(blue+"Enter number of fry orders: "+reset);
		while (fry < 0) //checks if input is greater than -1
		{
		    if (userinput.hasNextInt()) //checks if input is an int
		    {
		        fry = userinput.nextInt(); //assigns input to variable

		        if (fry < 0) //checks again if input is greater than -1
		        {
		        	//Error message if value is not greater than -1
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
		
		//prompts user for number of soda
		System.out.println(blue+"Enter number of sodas: "+reset);
		while (soda < 0) //checks if input is greater than -1
		{
		    if (userinput.hasNextInt()) //checks if input is an int
		    {
		        soda = userinput.nextInt(); //assigns input to variable

		        if (soda < 0) //checks again if input is greater than -1
		        {
		        	//Error message if value is not greater than -1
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
		
		//creates object
		Exercise3 order = new Exercise3();
		
		//assigns user inputs to methods
		order.setburg(burgs);
		order.setsalad(salad);
		order.setfries(fry);
		order.setsoda(soda);
		
		//displays total order cost
		System.out.printf(green+"The total cost of your order is: $%.2f.%s%n", order.foodcost(), reset);
		System.out.println();
		
		//displays total order nutrition
		System.out.println(green+"Your order has "+order.fat()+"g of fat, "+order.carbs()+"g of carbs, and "+order.fiber()+"g of fiber."+reset);

		userinput.close();
	}

}

/*
Each $1.85 hamburger has 9.0g of fat, 33.0g of carbs, and 1.0g of fiber.
Each $2.00 salad has 1.0g of fat, 11.0g of carbs, and 5.0g of fiber.
Each $1.30 order of fries has 11.0g of fat, 36.0g of carbs, and 4.0g of fiber.
Each $0.95 soda has 0.0g of fat, 38.0g of carbs, and 0.0g of fiber.

Enter number of hamburgers: 
2
Enter number of salads: 
1.2
Invalid input. Enter a valid integer greater than or equal to 0: 
1
Enter number of fry orders: 
3
Enter number of sodas: 
0
The total cost of your order is: $9.60.

Your order has 52.0g of fat, 185.0g of carbs, and 19.0g of fiber.
*/
