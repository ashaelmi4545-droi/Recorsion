import java.util.Arrays;

public class FibonacciUsingMemoization {

    static int fibonacci(int n, int[] memo) {

        if (n == 0) {
            return 0;
        }

        if (n == 1) {
            return 1;
        }

        if (memo[n] != -1) {
            return memo[n];
        }

        memo[n] = fibonacci(n - 1, memo)
                + fibonacci(n - 2, memo);

        return memo[n];
    }

    public static void main(String[] args) {

        int n = 6;

        int[] memo = new int[n + 1];

        Arrays.fill(memo, -1);

        System.out.println(fibonacci(n, memo));
    }
}