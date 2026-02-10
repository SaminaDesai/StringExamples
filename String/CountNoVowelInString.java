/*Q4. Write a program to count the number of vowels in a string.
 Input : Education
 Output : 5*/
import java.util.*;
public class CountNoVowelInString
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string");
		String str = sc.nextLine();
		
		/*char chars[] = str.toCharArray();
		int count=0;
		
		for(int i= 0; i<chars.length; i++)
		{
	
			if(chars[i]>='A' && chars[i]<='Z')
			{
				chars[i]=(char) (chars[i]+32);
			}
			
			if(chars[i]=='a' || chars[i]=='e' || chars[i]=='i' || chars[i]=='o' || chars[i]=='u')
			{
				
				count++;
			}
		}*/
		
		int count = 0;
		for(int i=0; i<str.length; i++)
		{
			char ch = str.charAt(i); //get character at index i
			 if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ||
                ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U')
			{
                count++;  // increase counter
			}
		
		System.out.println("Total vowels are: " + count);

	}
}
