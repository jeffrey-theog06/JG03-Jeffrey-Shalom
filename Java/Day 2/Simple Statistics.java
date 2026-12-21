import java.util.Arrays;
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();

            int[] arr = new int[n];
            double sum = 0;

            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
                sum += arr[i];
            }

            Arrays.sort(arr);

            for (int i = 0; i < k; i++) {
                sum -= arr[i];
                sum -= arr[n - 1 - i];
            }

            double average = sum / (n - 2 * k);

            System.out.printf("%.6f%n", average);
        }

        sc.close();
    }
}