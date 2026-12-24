import java.util.Scanner;

public class EmailValidation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter email: ");
        String s = sc.nextLine();

        int at = -1;
        int dot = -1;
        boolean flag = true;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '@') {
                if (at != -1) {
                    flag = false;
                    break;
                }
                at = i;
            }
        }

        if (at == -1 || at == 0 || at == s.length() - 1) {
            flag = false;
        }

        if (flag) {
            for (int i = at + 1; i < s.length(); i++) {
                if (s.charAt(i) == '.') {
                    dot = i;
                }
            }

            if (dot <= at + 1 || dot == s.length() - 1) {
                flag = false;
            }
        }

        if (flag)
            System.out.println("Valid email");
        else
            System.out.println("Invalid email");

        sc.close();
    }
}