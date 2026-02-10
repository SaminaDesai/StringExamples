/*Q27. Reverse each word but keep word order same.
 Input : Java is fun
 Output : avaJ si nuf*/


public class ReverseEachWord 
{
    public static void main(String[] args)
	{
        String str = "Java is fun";
        char[] ch = str.toCharArray();

        int start = 0;

        for (int i = 0; i <= ch.length; i++) {

            // End of word or string
            if (i == ch.length || ch[i] == ' ') {

                // Reverse current word
                for (int j = i - 1; j >= start; j--) {
                    System.out.print(ch[j]);
                }

                // Print space if not end of string
                if (i < ch.length) {
                    System.out.print(" ");
                }

                start = i + 1;
            }
        }
    }
}
