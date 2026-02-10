
/*Q39. Write a Java program to Enter the String and  Reverse it
  input : I am indian
  output : naidni ma I*/

import java.util.Scanner;

public class ReverseString {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter string: ");
        String str = sc.nextLine();

        char[] ch = str.toCharArray();

        // Traverse from end to start and print
        for (int i = ch.length - 1; i >= 0; i--) {
            System.out.print(ch[i]);
        }
    }
}
