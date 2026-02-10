/*Q23. Split the string into words and find the word with maximum length.
 Input : Java is very powerful
 Output : powerful*/
 
 import java.util.*;

public class MaxLengthOfWord
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string:");
        String str = sc.nextLine();

        String[] words = str.split(" "); // split string into words by space
        String maxWord = words[0];

        for(int i = 1; i < words.length; i++)
        {
            if(words[i].length() > maxWord.length())
            {
                maxWord = words[i];
            }
        }

        System.out.println("Word with maximum length: " + maxWord);
    }
}

