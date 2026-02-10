/*Q19. Write a program to count occurrence of a given character in a string.
  Input: programming, 
 	Character→ g
  Output: 2*/
  
import java.util.*;

public class CountCharacterOccurrence
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a string:");
        String str = sc.nextLine();

        System.out.println("Enter the character to count:");
        char chToCount = sc.next().charAt(0);

        int count = 0;

        // Traverse each character and compare
        for(int i = 0; i < str.length(); i++)
        {
            if(str.charAt(i) == chToCount)
            {
                count++;
            }
        }

        System.out.println("The character '" + chToCount + "' occurs " + count + " times.");
    }
}

