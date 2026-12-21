import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int x = sc.nextInt();

            boolean found = false;

            for (int i = 0; i < n; i++) {
                int num = sc.nextInt();

                if (num == x) {
                    found = true;
                }
            }

            System.out.println(found ? "YES" : "NO");
        }

        sc.close();
    }
}