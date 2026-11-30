/*

Program: Exercise3Main.java          Last Date of this Revision: November 23, 2026

Purpose: An application that allows the user to order burgers, salads, fries, and sodas, then displays total cost and nutrition.

*/

package Mastery;

import java.util.Scanner;

public class Exercise3Main 
{
	
		//defines colors
		private final static String blue = "\u001B[94m";
		private final static String green = "\u001B[32m";
		private final static String red = "\u001B[31m";
		private final static String reset = "\u001B[0m";
		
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