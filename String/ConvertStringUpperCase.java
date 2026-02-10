//Convert lower case string to upper case without using inbuilt method 

import java.util.*;
public class ConvertStringUpperCase
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("ENter a string");
		String s = sc.nextLine();
		
		/*String result = "";
		for(int i=0; i<s.length();i++)
		{
			char ch = s.charAt(i);
			
			if(ch>='a' && ch<='z')
			{
				ch = (char)(ch-32);
			}
			else if( ch>='A' && ch<='Z')
			{
				ch = (char)(ch+32);
			}
			
			result=result+ch;
		}
		
		System.out.println("Uppercase string: " + result);*/
		
		System.out.println("Uppercase string: " + s.toUpperCase());
		System.out.println("Lowercase string: " + s.toLowerCase());
		
	}
	
}