/*Q11. Write a program to print the first character of a string.
 Input : Apple
 Output : A*/
 
import java.util.*;
public class FirstCharOfString

{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string");
		String str = sc.nextLine();
		
		if(str.length()>0)
		{
			char ch = str.charAt(0);
			System.out.println(ch);
		}
		else
		{
			System.out.println("String is empty");
		}
		
	}
}
