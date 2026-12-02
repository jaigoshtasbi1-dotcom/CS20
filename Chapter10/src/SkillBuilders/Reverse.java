package SkillBuilders;

public class Reverse 
{

	public static void main(String[] args) 
	{
		int forward[] = new int[10];
		
		for(int g = 0; g < 10; g++)
		{
			forward[g] = (g+1);
		}
		
		for(int i = 0; i < forward.length; i++)
		{
			System.out.println(forward[i]);
		}
		
		System.out.println("");
		System.out.println("Countdown");
		
		for(int g = 0; g < 10; g++)
		{
			forward[g] = (10-g);
		}
		
		for(int i = 0; i < forward.length; i++)
		{
			System.out.println(forward[i]);
		}
	}
}
