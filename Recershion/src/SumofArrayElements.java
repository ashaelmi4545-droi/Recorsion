
public class SumofArrayElements  {

    static int sumArray(int[] arr, int n) {

        if (n == 0) {
            return 0;
        }

        return arr[n - 1] + sumArray(arr, n - 1);
    }

    public static void main(String[] args) {

        int[] numbers = {10, 20, 30, 40};

        System.out.println(sumArray(numbers, numbers.length));
    }
}