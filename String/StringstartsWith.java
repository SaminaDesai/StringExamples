//Implement startsWith method 
import java.util.*;
public class StringstartsWith
{
	static boolean myStartsWith(String s, String prefix)
	{
		if(s.length() < prefix.length())
			return false;
		
		for(int i=0; i<prefix.length(); i++)
		{
			if(s.charAt(i) != prefix.charAt(i))
				return false;
		}
		return true;
	}
	
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string");
		String s = sc.nextLine();
		
		System.out.println("Enter a prefix");
		String prefix = sc.nextLine();
		
		boolean result = myStartsWith(s,prefix);
		System.out.println("result is: " + result);
	}
}
