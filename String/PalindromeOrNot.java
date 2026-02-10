/*Q7. Write a program to check whether a string is palindrome or not.
 Input : madam
 Output : Palindrome*/
 
import java.util.*;
public class PalindromeOrNot
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string");
		String str = sc.nextLine();
		
		char ch[] = str.toCharArray();
		int start=0; 
		int end = ch.length - 1;
		
		boolean isPlindrome=true;
		
		for(int i=0; i<ch.length;i++)
		{
			while(start<end)
			{
				if(ch[start]!=ch[end])
				{
					isPlindrome = false;
					break;
				}
				
				start++;
				end--;
			}
			
		}
		
		if(isPlindrome)
		{
			System.out.println("String is palindrome");
		}
		else
		{
			System.out.println("not palindrome");
		}
	}
}
