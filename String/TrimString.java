//Trim string without using inbuilt method 
import java.util.*;
public class TrimString
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string");
		String s = sc.nextLine();
		
		//System.out.println(s.trim());
		
		char ch[] = s.toCharArray();
		
		int start = 0;
		int end = ch.length-1;
		
		while(start<=end && ch[start]==' ')
		{
			start++;
		}
		
		while(start<=end && ch[end]== ' ')
		{
			end--;
		}
		
		for(int i = start; i<=end; i++)
		{
			System.out.print(ch[i]);
		}
		
	}
	
}