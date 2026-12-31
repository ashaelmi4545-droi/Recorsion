public class IndirectRecursion {

    static void methodA(int n) {

        if (n <= 0) {
            return;
        }

        System.out.println("Method A: " + n);

        methodB(n - 1);
    }

    static void methodB(int n) {

        if (n <= 0) {
            return;
        }

        System.out.println("Method B: " + n);

        methodA(n - 1);
    }

    public static void main(String[] args) {

        methodA(3);
    }
}