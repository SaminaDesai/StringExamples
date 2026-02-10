/* Q24. Write a java program to convert first character of each word to uppercase.
   Input : java is easy
   Output : Java Is Easy */

import java.util.*;
public class ConFirstCharOfEachWorldInUpp
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter string ");
		String str = sc.nextLine();
		
		 // Split the string into words
        String words[] = str.split(" ");

        String result = "";

        // Loop through each word
        for (int i = 0; i < words.length; i++)
        {
            String word = words[i];

            // Convert first character to uppercase
            char firstChar = Character.toUpperCase(word.charAt(0));

            // Remaining part of the word
            String remaining = word.substring(1);

            // Combine and add space
            result = result + firstChar + remaining + " ";
        }

        // Print result
        System.out.println(result.trim());
		
		
	}
}