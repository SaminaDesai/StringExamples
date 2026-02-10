//Implement substring method with overloaded version 
import java.util.*;
public class subStringMethod
{
  static String mySubString(String s,int start)
   {
		String result = "";
		for(int i=start ; i<s.length(); i++)
		{
			result = result + s.charAt(i);
		}
		return result;
   }
   
    static String mySubString(String s,int start, int end)
   {
		String result = "";
		for(int i=start ; i<end; i++)
		{
			result = result + s.charAt(i);
		}
		return result;
   }
   
   public static void main(String args[])
   {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string:");
        String s = sc.nextLine();

        System.out.println("Enter start index:");
        int start = sc.nextInt();

        // Use first version
        String sub1 = mySubString(s, start);
        System.out.println("Substring from start index: " + sub1);

        System.out.println("Enter end index:");
        int end = sc.nextInt();

        // Use second version
        String sub2 = mySubString(s, start, end);
        System.out.println("Substring from start to end index: " + sub2);
		
		//String substr = s.substring(start,end);
		// System.out.println("Substring from start to end index: " + substr);
   }
}