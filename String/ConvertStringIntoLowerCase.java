/*Q9. Write a program to convert a string into lowercase.
 Input : HELLO
 Output : hello*/
 
 
import java.util.*;

public class ConvertStringIntoLowerCase
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string");
		String str = sc.nextLine();
		
		//System.out.println(str.toLowerCase());
		
		char ch [] = str.toCharArray();
		for(int i=0; i<ch.length;i++)
		{
			if(ch[i] >= 'A' && ch[i]<='Z')
			{
				ch[i] = (char) (ch[i]+32);
			}
			System.out.print(ch[i]);
		}
		
		
	}
}
