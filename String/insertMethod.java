//Implement the insert() method 
import java.util.*;
public class insertMethod
{
	static String myinsert(String s, int index, String value)
	{
		if(index<0)
			index=1;
		if(index>s.length())
			index=s.length();
		
		String result="";
		for(int i=0; i<s.length();i++)
		{
			if(i==index)
			{
				result=result+value;
			}
			
			result=result+s.charAt(i);
		}
		
		if(index==s.length())
		{
			result=result+value;
		}
		return result;
	}
	
	static String myinsert(String s, int index, int value)
	{
		if(index<0)
			index=1;
		if(index>s.length())
			index=s.length();
		
		String result="";
		for(int i=0; i<s.length();i++)
		{
			if(i==index)
			{
				result=result+value;
			}
			
			result=result+s.charAt(i);
		}
		
		if(index==s.length())
		{
			result=result+value;
		}
		return result;
		
	}
	
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string");
		String str=sc.next();
		
		System.out.println("Enter index");
		int index = sc.nextInt();
		
		System.out.println("Enter String");
		sc.nextLine();
		String value = sc.nextLine();
		
		String result1=myinsert(str,index,value);
		System.out.println("Result is : " + result1);
		
		System.out.println("Enter index");
		int ind = sc.nextInt();
		
		System.out.println("Enter value");
		sc.nextLine();
		int val = sc.nextInt();
		
		String result2=myinsert(str,ind,val);
		System.out.println("Result is : " + result2);
		
		
		
	}
}