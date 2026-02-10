/*Q3. Write a program to count total characters in a string (excluding spaces).
 Input : Java Language
 Output : 12*/

import java.util.*;
public class CountTotalCharInString
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string");
		String str = sc.nextLine();
		
		char chars[] = str.toCharArray();//convert to char array
		
		int count = 0; 
		 for (int i = 0; i < chars.length; i++)
		{
            if (chars[i] != ' ') {        // count only if not space
                count++;
            }
        }
		
		
		/*for(int i=0; i<str.length(); i++)
		{
			if(str.charAt(i) != ' ')//count only if not spaces
			{
				count++;
			}
		}*/
		
		 System.out.println("Total characters (excluding spaces): " + count);
	}
}
