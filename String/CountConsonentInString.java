/*Q5. Write a program to count consonants in a string.
 Input: Computer
 Output: 5
*/
import java.util.*;
public class CountConsonentInString
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string");
		String str = sc.nextLine();
		
		int count = 0;
		for(int i=0; i<str.length(); i++)
		{
			char ch = str.charAt(i); //get character at index i
			if(ch>='A' && ch<='Z')
			{	
				ch = (char)(ch+32);
			}
			
			if ((ch>='a' && ch<='z') && ch!= 'a'  && ch!='e' && ch!= 'i' && ch!='o' && ch!='u')
			{
                count++;  // increase counter
			}
		}
		
		System.out.println("Total vowels are: " + count);

	}
}
