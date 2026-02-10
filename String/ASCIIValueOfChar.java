/*Q17. Write a program to find ASCII value of a character from a string.
 Input : A
 Output : 65*/



import java.util.*;

public class ASCIIValueOfChar
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string:");
        String str = sc.nextLine();

        // Take the first character (or you can take any index)
        char ch = str.charAt(0);

        // Convert char to int to get ASCII value
        int ascii = (int) ch;

        System.out.println("ASCII value of " + ch + " is: " + ascii);
    }
}
