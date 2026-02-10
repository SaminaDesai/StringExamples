//Implement endsWith() method by own logic 
import java.util.*;
public class StringendsWith
{
	static boolean myEndsWith(String s,String suffix)
	{
		if(suffix.length() > s.length())
		{
			return false;
		}
		
		int i = s.length()-1;
		int j = suffix.length()-1;
		
		while(j>=0)
		{
			if(s.charAt(i) != suffix.charAt(j))
				return false;
			
			i--;
			j--;
		}
		return true;
	}
	
	
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string");
		String s = sc.nextLine();
		
		System.out.println("Enter a suffix");
		String suffix = sc.nextLine();
		
		boolean result = myEndsWith(s,suffix);
		System.out.println("result is: " + result);
		
		
		
		/*boolean b = s.endsWith("samina");
		if(b)
		{
			System.out.println("String ends with samina");
		}
		else
		{
			System.out.println("String not ends with samina");
		}*/
		
		
	}
}