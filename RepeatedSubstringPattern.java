/*
🧩 Problem Statement
Check if a string can be constructed by repeating a substring.
Given a string s, determine if it can be formed by repeating a smaller substring multiple times.
🔍 Example
- "abab" → ✅ True ("ab" repeated twice)
- "abcabcabc" → ✅ True ("abc" repeated thrice)
- "abcd" → ❌ False

🧠 Logic Explanation
- Double the string: doubled = s + s
- Remove first and last characters: doubled.substr(1, doubled.size() - 2)
- Search for original string s inside this trimmed version:
- If s is found, it means s is made of repeating patterns.
*/
import java.util.Scanner;
public class RepeatedSubstringPattern{
    public static boolean RepeatedSubstring(String s){
        String doubled = s + s;
        String trimmed = doubled.substring(1,doubled.length() - 1);
        return trimmed.contains(s);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string to check for repeated substring pattern:");
        String input = sc.nextLine();
        boolean result = RepeatedSubstring(input);
        System.out.println("Result: " + result);
        sc.close();
    }
}
