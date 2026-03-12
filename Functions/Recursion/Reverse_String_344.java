public class Reverse_String_344 {


        public static void reverseString(char[] s) {
            helper(s, 0, s.length - 1);
        }

        private static void helper(char[] s, int left, int right) {
            // Base case: when pointers meet or cross, stop
            if (left >= right) return;

            // Swap characters
            char temp = s[left];
            s[left] = s[right];
            s[right] = temp;

            // Move inward and recurse
            helper(s, left + 1, right - 1);
        }

        // Main method to test
        public static void main(String[] args) {
            char[] s = {'h', 'e', 'l', 'l', 'o'};

            System.out.println("Before: " + java.util.Arrays.toString(s));

            reverseString(s);

            System.out.println("After:  " + java.util.Arrays.toString(s));
        }


}
