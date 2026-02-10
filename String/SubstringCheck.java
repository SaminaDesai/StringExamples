/*Q20. Write a program to check whether a string contains a substring.
 Input: Java Programming, 
Java
 Output : Substring found*/
 
 
 import java.util.*;

public class SubstringCheck
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the main string:");
        String str = sc.nextLine();

        System.out.println("Enter the substring to search:");
        String sub = sc.nextLine();

        boolean found = false;

        // Loop through main string
        for(int i = 0; i <= str.length() - sub.length(); i++)
        {
            int j;
            for(j = 0; j < sub.length(); j++)
            {
                if(str.charAt(i + j) != sub.charAt(j))
                {
                    break;
                }
            }
            if(j == sub.length())
            {
                found = true;
                break;
            }
        }

        if(found)
            System.out.println("Substring found");
        else
            System.out.println("Substring not found");
    }
}

