/*

Program: Exercise3.java          Last Date of this Revision: November 23, 2026

Purpose: An application that allows the user to order burgers, salads, fries, and sodas, then displays total cost and nutrition.

*/

package Mastery;


public class Exercise3 
{
	//declaration
	private int hamburgers;
	private int salads;
	private int fries;
	private int sodas;
	
	//defines colors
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

}