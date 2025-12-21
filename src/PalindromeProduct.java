/*A palindromic number reads the same both ways. The largest palindrome made from the product of two 2-digit numbers is 9009 = 91 × 99.

Find the largest palindrome made from the product of two n-digit numbers. */


public class PalindromeProduct {

    public static int largestPalindromeProduct(int n) {
        int max = (int) Math.pow(10, n) - 1;
        int min = (int) Math.pow(10, n - 1);

        System.out.println(max);
        System.out.println(min);

        int largest = 0;

        for (int i = max; i >= min; i--) {
            for (int j = i; j >= min; j--) {
                int product = i * j;

                // Optimization: stop inner loop early
                if (product <= largest) {
                    break;
                }

                if (isPalindrome(product)) {
                    largest = product;
                }
            }
        }

        return largest;
    }

    private static boolean isPalindrome(int num) {
        String str = Integer.toString(num);
        String reversed = new StringBuilder(str).reverse().toString();
        return str.equals(reversed);
    }

    public static void main(String[] args) {
        System.out.println(largestPalindromeProduct(2));
    }
}
