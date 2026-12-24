import java.util.Scanner;

public class MobileValidation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter mobile number: ");
        String s = sc.nextLine();

        boolean flag = true;

        if (s.length() != 10) {
            flag = false;
        } else {
            for (int i = 0; i < s.length(); i++) {
                if (s.charAt(i) < '0' || s.charAt(i) > '9') {
                    flag = false;
                    break;
                }
            }
        }

        if (flag)
            System.out.println("Valid mobile number");
        else
            System.out.println("Invalid mobile number");

        sc.close();
    }
}