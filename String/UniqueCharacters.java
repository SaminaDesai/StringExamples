
/*Q22. Print only unique characters while maintaining original order.
 Input : banana
 Output : ban*/



import java.util.*;

public class UniqueCharacters
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string:");
        String str = sc.nextLine();

        String result = ""; // to store unique characters

        for(int i = 0; i < str.length(); i++)
        {
            char ch = str.charAt(i);

            // check if character already in result
            boolean found = false;
            for(int j = 0; j < result.length(); j++)
            {
                if(result.charAt(j) == ch)
                {
                    found = true;
                    break;
                }
            }

            if(!found)
            {
                result = result + ch; // add unique character
            }
        }

        System.out.println("Unique characters: " + result);
    }
}
