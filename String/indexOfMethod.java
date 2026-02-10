//Implement the indexOf() method 
import java.util.*;
public class indexOfMethod
{
	static int myindexOf(String s,char ch)
	{
		for(int i=0; i<s.length(); i++)
		{
			if(ch==s.charAt(i))
			{
				return i;
			}
		}
		return -1;
	}
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a string");
		String s = sc.nextLine();
	
		System.out.println("Enter a char");
		char ch = sc.next().charAt(0);
		
		int index = myindexOf(s,ch);
		if(index != -1)
		{
			System.out.println(  ch + " Char found at index " + index);
		}
		else
		{
			System.out.println("char " + ch + "not found in string");
		}
	}
}