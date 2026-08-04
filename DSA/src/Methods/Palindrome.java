package Methods;


import java.util.Scanner;

public class Palindrome {
    static boolean isPalan(int n) {

        int original = n;
        int rev = 0;

        while (n > 0) {
            int digit = n % 10;
            rev = rev * 10 + digit;
            n = n / 10;
        }

        return original == rev;
    }

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = s.nextInt();

        if (isPalan(n)) {
            System.out.println(" is a Palindrome");
        } else {
            System.out.println(" is not a Palindrome");
        }
    }
}



