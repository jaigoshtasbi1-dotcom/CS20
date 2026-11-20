package SkillBuilders;

public class Rectangle 
{
	private double length;
	private double width;
	
	public Rectangle()
	{
		length = 1;
		width = 1;
	}
	
	public Rectangle(double l, double w)
	{
		length = l;
		width = w;
	}
	
	public void setDimensions(double l, double w)
	{
		length = l;
		width = w;
	}
	
	public String getDimensions()
	{
		String dimensions;
		dimensions = "Rectangle has length "+length+" and width "+width+".";
		return(dimensions);
	}
	
	public double area()
	{
		double area;
		area = length * width;
		return(area);
	}
	
	public static String areaformula()
	{
		String formula;
		formula = "The formula for the area of a rectangle is length * width";
		return(formula);
	}
	
	public boolean equals(Object r)
	{
		Rectangle testObj = (Rectangle)r;
		
		if(testObj.length == length && testObj.width == width)
		{
			return(true);
		}
		else
		{
			return(false);
		}
	}

}
