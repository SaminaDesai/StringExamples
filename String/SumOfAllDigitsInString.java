 /*Q41. Write a program to enter the String and sum of the all Digits in a given String
   input : abcd123pqe12mn12abc
   output is  Sum is  147
   (note  sum of number is 123+12+12 =147)*/
   
  import java.util.Scanner;

public class SumOfAllDigitsInString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter string: ");
        String str = sc.nextLine();

        int sum = 0;
        int num = 0; // to store current number

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch >= '0' && ch <= '9') {
                // Build the number digit by digit
                num = num * 10 + (ch - '0');
            } else {
                // When non-digit occurs, add num to sum and reset
                sum += num;
                num = 0;
            }
        }

        // Add last number if string ends with digit
        sum += num;

        System.out.println("Sum is " + sum);
    }
}

