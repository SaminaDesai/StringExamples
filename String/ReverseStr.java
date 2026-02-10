/*Q6. Write a program to reverse a given string.
 Input : Java
 Output : avaJ*/


import java.util.*;

public class ReverseStr
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string");
		String str = sc.nextLine();
		
		/*StringBuffer sb = new StringBuffer(str);
		sb.reverse();
		System.out.println(sb);*/
		
		char ch[] = str.toCharArray();
		int start = 0;
		int end = ch.length-1;
		for(int i=0; i<ch.length;i++)
		{
			while(start<end)
			{
				char temp = ch[start];
				ch[start]= ch[end];
				ch[end]=temp;
				
				start++;
				end--;	
			}
		}
		
		System.out.println(ch);
		
		
		
	}
}



