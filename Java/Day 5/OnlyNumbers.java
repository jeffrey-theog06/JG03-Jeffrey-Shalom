import java.util.Scanner;

public class OnlyNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String s = sc.nextLine();

        boolean flag = true;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) < '0' || s.charAt(i) > '9') {
                flag = false;
                break;
            }
        }

        if (flag && s.length() > 0)
            System.out.println("Only numbers");
        else
            System.out.println("Not only numbers");

        sc.close();
    }
}