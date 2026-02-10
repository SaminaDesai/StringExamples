/*Q15. Write a program to count digits in a string.
 Input : abc123
 Output : 3*/
 
import java.util.*;

public class CountDigitsInString
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string");
        String str = sc.nextLine();

        int count = 0;

        for(int i = 0; i < str.length(); i++)
        {
            char ch = str.charAt(i);

            if(ch >= '0' && ch <= '9')
            {
                count++;
            }
        }

        System.out.println(count);
    }
}


/*int count = 0;

        for(int i = 0; i < str.length(); i++)
        {
            char ch = str.charAt(i);

            if(Character.isDigit(ch)) // built-in method
            {
                count++;
            }
        }*/
		
		
	



