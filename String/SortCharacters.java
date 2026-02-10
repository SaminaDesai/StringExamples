/*Q30. Write a java program to arrange characters in ascending order.
 Input : dcba
 Output : abcd*/
 
 public class SortCharacters 
 {
    public static void main(String[] args)
	{

        String str = "dcba";
        char[] ch = str.toCharArray();

        // Bubble sort logic
        for (int i = 0; i < ch.length - 1; i++) {
            for (int j = i + 1; j < ch.length; j++) {
                if (ch[i] > ch[j]) {
                    // Swap
                    char temp = ch[i];
                    ch[i] = ch[j];
                    ch[j] = temp;
                }
            }
        }

        // Print sorted characters
        for (int i = 0; i < ch.length; i++) {
            System.out.print(ch[i]);
        }
    }
}

