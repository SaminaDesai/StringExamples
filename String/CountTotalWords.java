/*Q10. Write a program to count total words in a string.
 Input : Java is easy
 Output : 3
*/
 
import java.util.*;

public class CountTotalWords
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string");
		String str = sc.nextLine();
		
		/*int count=0;
		
		//char ch [] = str.toCharArray();
		for(int i=0; i<str.length();i++)
		{
			char ch = str.charAt(i);
			if(ch==' ')
			{
				count++;
			}
		}
		
		System.out.println(count+1);*/
		
		 str = str.trim();
		 String[] words = str.split("\\s+");
		
		System.out.println("total words are: " + words.length);
		
	
		
	}
}
