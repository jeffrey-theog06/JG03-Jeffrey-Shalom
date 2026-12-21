import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();

            int previous = -1;
            int count = 0;

            for (int i = 0; i < n; i++) {
                int current = sc.nextInt();

                if (current != previous) {
                    count++;
                }

                previous = current;
            }

            System.out.println(count);
        }

        sc.close();
    }
}