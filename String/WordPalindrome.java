/*Q26. Write a java program to check each word separately to see if it reads same forward and backward.
 Input : madam level noon java
 Output : madam level noon*/


public class WordPalindrome 
{
    public static void main(String[] args) 
	{

        String str = "madam level noon java";
        char[] ch = str.toCharArray();

        int start = 0;

        for (int i = 0; i <= ch.length; i++) {

            // Word end or string end
            if (i == ch.length || ch[i] == ' ') {
                int left = start;
                int right = i - 1;
                boolean isPalindrome = true;

                while (left < right) {
                    if (ch[left] != ch[right]) {
                        isPalindrome = false;
                        break;
                    }
                    left++;
                    right--;
                }

                // Print word if palindrome
                if (isPalindrome) {
                    for (int j = start; j < i; j++) {
                        System.out.print(ch[j]);
                    }
                    System.out.print(" ");
                }

                start = i + 1; // next word start
            }
        }
    }
}
