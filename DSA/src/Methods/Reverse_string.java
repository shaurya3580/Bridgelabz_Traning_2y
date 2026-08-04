package Methods;
import java.util.Scanner;
public class Reverse_string {

        static int reverse(int n) {
            int rev = 0;

            while (n > 0) {
                int digit = n % 10;
                rev = rev * 10 + digit;
                n = n / 10;
            }

            return rev;
        }

        public static void main(String[] args) {
            Scanner s = new Scanner(System.in);

            System.out.print("Enter a number: ");
            int n = s.nextInt();

            int reversed = reverse(n);
            System.out.println("Reversed number: " + reversed);

    }
}
