/*Q21. Traverse the string and count how many times each character appears.
 Input : programming
 Output : p=1 r=2 o=1 g=2 a=1 m=2 i=1 n=1*/
 
import java.util.*;

public class CharacterFrequency
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string:");
        String str = sc.nextLine();

        int n = str.length();
        boolean[] visited = new boolean[n]; // already counted characters

        for(int i = 0; i < n; i++)
        {
            if(visited[i] == true)
                continue; // skip if character already counted

            int count = 1;
            for(int j = i + 1; j < n; j++)
            {
                if(str.charAt(i) == str.charAt(j))
                {
                    count++;
                    visited[j] = true; // mark as counted
                }
            }

            System.out.println(str.charAt(i) + " = " + count);
        }
    }
}


