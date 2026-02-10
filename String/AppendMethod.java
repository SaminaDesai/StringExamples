//Implement the append() method with overloaded version 
import java.util.*;
public class AppendMethod
{
	static String myappend(String str, String data)
	{
		String result="";
		
		for(int i=0; i<str.length();i++)
		{
			result = result+str.charAt(i);
		}
		
		for(int i=0; i<data.length();i++)
		{
			result=result+data.charAt(i);
		}
		return result;
	}

	
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string");
		String str=sc.nextLine();
		
		System.out.println("Enter data");
		String data = sc.nextLine();
		
		String result=myappend(str,data);
		System.out.println("Result is : " + result);
	}
}