/*Q12. Write a program to print the last character of a string.
 Input : India
 Output : a*/
 
import java.util.*;
public class LastCharOfString

{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string");
		String str = sc.nextLine();
		
		
		if(str.length()>0)
		{
			char ch = str.charAt(str.length()-1);
			System.out.println(ch);
		}
		else
		{
			System.out.println("String is empty");
		}
		
		
	}
}
