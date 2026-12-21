import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();

            int last = n % 10;

            while (n >= 10) {
                n /= 10;
            }

            System.out.println(n + last);
        }

        sc.close();
    }
}