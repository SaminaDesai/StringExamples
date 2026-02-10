/*Q40. Write a java program to Enter the String and  count occurrences 
of a all character in given string.
 input : abcdabcdefab
  a--->3
  b--->3
  c--->2
  d--->2
  e--->1
  f--->1*/
  
 import java.util.Scanner;

public class CountOccurenceOfAllChar{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter string: ");
        String str = sc.nextLine();

        char[] ch = str.toCharArray();
        int count[] = new int[256]; // ASCII array to store frequency

        // Count frequency of each character
        for (int i = 0; i < ch.length; i++) {
            count[ch[i]]++;
        }

        // Print frequency of each character (in order of appearance)
        for (int i = 0; i < ch.length; i++) {
            if (count[ch[i]] != 0) {
                System.out.println(ch[i] + " ---> " + count[ch[i]]);
                count[ch[i]] = 0; // avoid repeating characters
            }
        }
    }
}

