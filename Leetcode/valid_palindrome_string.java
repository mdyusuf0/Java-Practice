
// 125. Valid Palindrome
// Easy
// Topics
// premium lock icon
// Companies
// A phrase is a palindrome if, after converting all uppercase letters into lowercase letters and removing all non-alphanumeric characters, it reads the same forward and backward. Alphanumeric characters include letters and numbers.

// Given a string s, return true if it is a palindrome, or false otherwise.

// Example 1:
// Input: s = "A man, a plan, a canal: Panama"
// Output: true
// Explanation: "amanaplanacanalpanama" is a palindrome

// Example 2
// Input: s = "race a car"
// Output: false
// Explanation: "raceacar" is not a palindrome.

public class valid_palindrome_string {
    public static boolean isPalindrome(String s) {
       
       int left=0;
       int right=s.length()-1;
       while (left<=right) {
        char l= Character.toLowerCase(s.charAt(left));
        if(!Character.isLetterOrDigit(l)) { left++; continue;}
        char r =Character.toLowerCase(s.charAt(right));

        if(!Character.isLetterOrDigit(r)) {
            right--;
            continue;
        }
        if(l!=r) return false;
       }
       return true;
        }
    public static void main(String[] args) {
         String s="A man, a plan, a canal: Panama";
         System.out.println(isPalindrome(s));
         
    }
}
