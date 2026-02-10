/*Q18. Write a program to replace a character in a string.
 Input: banana, 
replace a with o
 Output : bonono*/
 

import java.util.*;

public class ReplaceCharacter
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string:");
        String str = sc.nextLine();

        System.out.println("Enter character to replace:");
        char oldChar = sc.next().charAt(0);

        System.out.println("Enter new character:");
        char newChar = sc.next().charAt(0);

        String result = "";

        // Traverse the string and replace character manually
        for(int i = 0; i < str.length(); i++)
        {
            char ch = str.charAt(i);
            if(ch == oldChar)
            {
                result = result + newChar; // replace
            }
            else
            {
                result = result + ch; // keep original
            }
        }

        System.out.println("Resulting string: " + result);
    }
}
