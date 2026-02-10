/*Q13. Write a program to compare two strings.
 Input: String1- Java, String2- Java
 Output : Strings are equal*/
 
import java.util.*;
public class CompareTwoString
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter first string");
		String s1 = sc.nextLine();
		System.out.println("Enter second string");
		String s2 = sc.nextLine();
		
		/*if(str1.equals(str2))
		{
			System.out.println("Equal");
		}
		else
		{
			System.out.println("Not equals");
		}*/
		
		boolean flag = true;
		
		if(s1.length()!=s2.length())
		{
			flag = false;
		}
		else
		{
			for(int i=0; i<s1.length(); i++)
			{
				if(s1.charAt(i)!=s2.charAt(i))
				{
					flag=false;
					break;
				}
			}
		}
		
		if(flag)
		{
			System.out.println("Strings are equals");
		}
		else
		{
			System.out.println("Strings are not equals");
		}
		
		
		
	}
}

