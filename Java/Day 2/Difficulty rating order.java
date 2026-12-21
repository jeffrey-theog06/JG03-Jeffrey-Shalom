import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int previous = sc.nextInt();

            boolean ordered = true;

            for (int i = 1; i < n; i++) {
                int current = sc.nextInt();

                if (current < previous) {
                    ordered = false;
                }

                previous = current;
            }

            System.out.println(ordered ? "Yes" : "No");
        }

        sc.close();
    }
}