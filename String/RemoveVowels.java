/*Q29. Write a java program to remove a, e, i, o, u from the string.
 Input : education
 Output : dctn*/


public class RemoveVowels {
    public static void main(String[] args) {

        String str = "education";
        char[] ch = str.toCharArray();

        for (int i = 0; i < ch.length; i++) {

            // जर character vowel नसेल तर print करा
            if (ch[i] != 'a' && ch[i] != 'e' &&
                ch[i] != 'i' && ch[i] != 'o' &&
                ch[i] != 'u') {

                System.out.print(ch[i]);
            }
        }
    }
}
