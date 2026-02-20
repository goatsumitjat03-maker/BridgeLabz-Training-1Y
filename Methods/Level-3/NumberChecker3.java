import java.util.*;

class NumberChecker3 {

        public static int countDigits(int num) {
        int count = 0;

        while (num != 0) {
            count++;
            num = num / 10;
        }
        return count;
    }
   
    public static int[] storeDigits(int num) {
        int n = countDigits(num);
        int[] digits = new int[n];

        for (int i = n - 1; i >= 0; i--) {
            digits[i] = num % 10;
            num = num / 10;
        }
        return digits;
    }

      public static int[] reverseArray(int[] arr) {
        int n = arr.length;
        int[] rev = new int[n];

        for (int i = 0; i < n; i++) {
            rev[i] = arr[n - 1 - i];
        }
        return rev;
    }
   
    public static boolean compareArrays(int[] a, int[] b) {

        if (a.length != b.length)
            return false;

        for (int i = 0; i < a.length; i++) {
            if (a[i] != b[i])
                return false;
        }
        return true;
    }
   
    public static boolean isPalindrome(int num) {
        int[] digits = storeDigits(num);
        int[] rev = reverseArray(digits);

        return compareArrays(digits, rev);
    }
    
    public static boolean isDuckNumber(int num) {

        int[] digits = storeDigits(num);

        for (int i = 1; i < digits.length; i++) {
            if (digits[i] == 0)
                return true;
        }
        return false;
    }
}

public class Main {
    public static void main(String[] args) {

        int number = 12021;

        System.out.println("Digits Count: "
                + NumberChecker.countDigits(number));

        int[] digits = NumberChecker.storeDigits(number);

        System.out.print("Digits: ");
        for (int d : digits)
            System.out.print(d + " ");

        int[] rev = NumberChecker.reverseArray(digits);

        System.out.print("\nReversed Digits: ");
        for (int r : rev)
            System.out.print(r + " ");

        System.out.println("\nPalindrome: "
                + NumberChecker.isPalindrome(number));

        System.out.println("Duck Number: "
                + NumberChecker.isDuckNumber(number));
    }
}