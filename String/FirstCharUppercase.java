/*Q24. Write a java program to convert first character of each word to uppercase.
 Input : java is easy
 Output : Java Is Easy*/
 
import java.util.*;

public class FirstCharUppercase 
{
    public static void main(String[] args) 
	{
        String str = "java is easy";
        char[] ch = str.toCharArray();

        // Capitalize first character
        ch[0] = Character.toUpperCase(ch[0]);

        for (int i = 1; i < ch.length; i++) 
		{
            // If previous character is space
            if (ch[i - 1] == ' ') {
                ch[i] = Character.toUpperCase(ch[i]);
            }
        }

        System.out.println(new String(ch));
    }
}

public class FirstCharUppercase {
    public static void main(String[] args) {
        String str = "java is easy";
        char ch[] = str.toCharArray();

        // First character
        if (ch[0] >= 'a' && ch[0] <= 'z') {
            ch[0] = (char)(ch[0] - 32);
        }

        for (int i = 1; i < ch.length; i++) {
            // If previous character is space
            if (ch[i - 1] == ' ' && ch[i] >= 'a' && ch[i] <= 'z') {
                ch[i] = (char)(ch[i] - 32);
            }
        }

        // Print result
        for (int i = 0; i < ch.length; i++) {
            System.out.print(ch[i]);
        }
    }
}

