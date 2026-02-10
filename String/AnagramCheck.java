/*Q25. Two strings are anagrams if they contain same characters with same frequency.
 Input : listen, silent
 Output : Anagram*/
 
public class AnagramCheck 
{
    public static void main(String[] args) 
	{

        String s1 = "listen";
        String s2 = "silent";

        // If lengths are not equal, not anagram
        if (s1.length() != s2.length()) {
            System.out.println("Not Anagram");
            return;
        }

        int count[] = new int[256]; // ASCII characters

        // Count frequency of first string
        for (int i = 0; i < s1.length(); i++) {
            count[s1.charAt(i)]++;
        }

        // Reduce frequency using second string
        for (int i = 0; i < s2.length(); i++) {
            count[s2.charAt(i)]--;
        }

        // Check if all frequencies are zero
        boolean isAnagram = true;
        for (int i = 0; i < 256; i++) {
            if (count[i] != 0) {
                isAnagram = false;
                break;
            }
        }

        if (isAnagram)
            System.out.println("Anagram");
        else
            System.out.println("Not Anagram");
    }
}

