/*Q28. Write a java program to Check character whose frequency is 1 and appears first.
 Input : swiss
 Output : w*/
 
public class FirstNonRepeatingChar 
{
    public static void main(String[] args) 
	{

        String str = "swiss";
        char[] ch = str.toCharArray();

        int count[] = new int[256]; // ASCII frequency

        // Count frequency of each character
        for (int i = 0; i < ch.length; i++) {
            count[ch[i]]++;
        }

        // Find first character with frequency 1
        for (int i = 0; i < ch.length; i++) {
            if (count[ch[i]] == 1) {
                System.out.println(ch[i]);
                break;
            }
        }
    }
}

