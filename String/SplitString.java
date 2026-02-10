//Split string without using inbuilt 
import java.util.*;
public class SplitString
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string");
		String s = sc.nextLine();
		
		/*String words[] = s.split(",");
		
		for(int i=0; i<words.length;i++)
		{
			System.out.println("After Split the string: " + words[i]);
		
		}*/
		
		String result = "";
		for(int i=0; i<s.length(); i++)
		{	
			char ch = s.charAt(i);
			if(ch != ' ')
			{
				result = result+ch;
			}
			else
			{ 
				System.out.println(result);
				result="";
			}
		}
		
		System.out.println(result);
		
	}
	
}