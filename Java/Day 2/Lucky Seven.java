import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.next();

        if (s.charAt(6) == '7') {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }

        sc.close();
    }
}