//551. Student Attendance Record
//You are given a string s representing an attendance record for a student where each character signifies whether the student was absent, late, or present on that day. The record only contains the following three characters:
//
//'A': Absent.
//'L': Late.
//'P': Present.
//The student is eligible for an attendance award if they meet both of the following criteria:
//
//The student was absent ('A') for strictly fewer than 2 days total.
//The student was never late ('L') for 3 or more consecutive days.
//Return true if the student is eligible for an attendance award, or false otherwise.
//Example 1:
//Input: s = "PPALLP"
//Output: true
//Explanation: The student has fewer than 2 absences and was never late 3 or more consecutive days.
//Example 2:
//
//Input: s = "PPALLL"
//Output: false
//Explanation: The student was late 3 consecutive days in the last 3 days, so is not eligible for the award.
//
//
//Constraints:
//
//1 <= s.length <= 1000
//s[i] is either 'A', 'L', or 'P'.


import java.util.Scanner;

import java.util.Scanner;

class Solution {
    public static boolean checkRecord(String s) {
        int CountL = 0;
        int CountA = 0;

        for (int i = 0; i < s.length(); i++) {

            // Count A
            if (s.charAt(i) == 'A') {
                CountA++;
                if (CountA == 2) {       // ✔ must return false immediately
                    return false;
                }
            }

            // Count L (consecutive)
            if (s.charAt(i) == 'L') {
                CountL++;               // ✔ increase
                if (CountL == 3) {       // ✔ three consecutive L
                    return false;
                }
            } else {
                CountL = 0;             // ✔ reset when not L
            }
        }

        return true;                    // ✔ everything passed
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        boolean answer = checkRecord(s);
        System.out.println(answer);
    }
}


//class Solution {
//    public boolean checkRecord(String s) {
//        int countA = 0, countL = 0;
//
//        for (char ch : s.toCharArray()) {
//            if (ch != 'L') countL = 0;
//            if (ch == 'L') countL++;
//            if (ch == 'A') countA++;
//            if (countA == 2 || countL == 3) return false;
//        }
//
//        return true;
//    }
//}