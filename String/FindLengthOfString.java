/*Q2. Write a program to find the length of a string.
 Input : Programming
 Output : 11*/
import java.util.*;
public class FindLengthOfString
{
	public static void main(String args[])
	{
		/*Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string");
		String str = sc.nextLine();
		
		int count = 0;
		for(int i=0; i<str.length();i++)
		{
			count++;
		}
		
		System.out.println(count);*/
		
		String str = "programming";
		int length = str.length();
		
		System.out.println( "Length of string is: " + length);
	}
}
