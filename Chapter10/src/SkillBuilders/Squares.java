package SkillBuilders;

public class Squares 
{

	public static void main(String[] args) 
	{
		int[] index = new int[5];
		
		for(int g = 0; g<5; g++)
		{
			index[g] = (g+1)*(g+1);
		}
		
		for(int i = 0; i < index.length; i++)
		{
			System.out.println((i+1)+" -> "+index[i]);
		}
	}
}
