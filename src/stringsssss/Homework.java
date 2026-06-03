package stringsssss;

import java.util.Arrays;

public class Homework {

    public static void main(String[] args) {

        //  Anagram
        String s1 = "Care";
        String s2 = "Race";

        s1 = s1.toLowerCase();
        s2 = s2.toLowerCase();

        if (s1.length() != s2.length()) {
            System.out.println("Not an Anagram");
        } else {
            char[] a1 = s1.toCharArray();
            char[] a2 = s2.toCharArray();

            Arrays.sort(a1);
            Arrays.sort(a2);

            if (Arrays.equals(a1, a2))
                System.out.println("Anagram");
            else
                System.out.println("Not an Anagram");
        }

        // Count vowels
        String str1 = "nivethitha rajeswari";
        int count = 0;

        str1 = str1.toLowerCase();

        for (int i = 0; i < str1.length(); i++) {
            char ch = str1.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
                count++;
        }

        System.out.println("Number of vowels: " + count);

        // Remove Duplicate 
        String str2 = "nivethitha";
        String result = "";

        for (int i = 0; i < str2.length(); i++) {
            char ch = str2.charAt(i);
            if (result.indexOf(ch) == -1) {
                result += ch;
            }
        }

        System.out.println("After removing duplicates: " + result);

        //  Pangram 
        String str3 = "The quick brown fox jumps over the lazy dog";
        str3 = str3.toLowerCase();
        int flag = 1;

        for (char ch = 'a'; ch <= 'z'; ch++) {
            if (!str3.contains(String.valueOf(ch))) {
                flag = 0;
                break;
            }
        }

        if (flag == 1)
            System.out.println("Pangram");
        else
            System.out.println("Not a Pangram");
    }
}
