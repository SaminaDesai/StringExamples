/*Q16. Write a program to remove all spaces from a string.
 Input : Java Programming
 Output : JavaProgramming*/
 
import java.util.*;

public class RemoveSpaces
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string:");
        String str = sc.nextLine();

        String result = "";

        // Traverse the string character by character
        for(int i = 0; i < str.length(); i++)
        {
            char ch = str.charAt(i);

            if(ch != ' ') // only add non-space characters
            {
                result = result + ch;
            }
        }

        System.out.println("String without spaces: " + result);
    }
}
