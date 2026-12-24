import java.util.Scanner;

public class Wordle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            String s1 = sc.next();
            String s2 = sc.next();

            String result = "";

            for (int i = 0; i < 5; i++) {
                if (s1.charAt(i) == s2.charAt(i)) {
                    result = result + "G";
                } else {
                    result = result + "B";
                }
            }

            System.out.println(result);
        }

        sc.close();
    }
}