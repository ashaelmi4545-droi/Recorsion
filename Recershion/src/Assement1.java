public class Assement1 {

    public static int power(int x, int n) {

        // Base case
        if (n == 0) {
            return 1;
        }

        // Recursive case
        return x * power(x, n - 1);
    }

    public static void main(String[] args) {

        System.out.println("2^4 = " + power(2, 4));
        System.out.println("3^3 = " + power(3, 3));
        System.out.println("5^0 = " + power(5, 0));
    }
}