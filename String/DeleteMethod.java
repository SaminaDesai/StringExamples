//Implement the delete() method 
import java.util.*;
public class DeleteMethod
{
	static String mydelete(String s, int start, int end)
	{
		if(start<0)
			start=0;
		if(s.length()< end)
			end=s.length();
		if(start>=end)
			return s;
		
		int newlength=s.length()-(end-start);
		char result[]=new char[newlength];
		
		int k=0;
		
		//// copy characters before start
		for(int i=0; i<start;i++)
		{
			result[k++]=s.charAt(i);
		}
		
		
		// copy characters after end-1
		for(int i=end; i<s.length(); i++)
		{
			result[k++]=s.charAt(i);
		}
		
		// // convert char array to string manually
		String str = "";
		for(int i=0; i<result.length; i++)
		{
			str = str+result[i];
		}
		return str;
	}
	
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter string");
		String s = sc.nextLine();
		
		System.out.println("Enter start index");
		int start = sc.nextInt();
		
		System.out.println("Enter end index");
		int  end = sc.nextInt();
		
		String result=mydelete(s,start,end);
		System.out.println("Result is : " + result);
	
	}
}