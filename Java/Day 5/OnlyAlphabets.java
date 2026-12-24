import java.util.Scanner;

public class OnlyAlphabets {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String s = sc.nextLine();

        boolean flag = true;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (!((ch >= 'A' && ch <= 'Z') ||
                  (ch >= 'a' && ch <= 'z'))) {
                flag = false;
                break;
            }
        }

        if (flag && s.length() > 0)
            System.out.println("Only alphabets");
        else
            System.out.println("Not only alphabets");

        sc.close();
    }
}