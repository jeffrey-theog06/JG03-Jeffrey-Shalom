import java.util.Scanner;

public class DNAStorage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();

            String result = "";

            for (int i = 0; i < n; i += 2) {
                String pair = s.substring(i, i + 2);

                if (pair.equals("00")) {
                    result = result + "A";
                } 
                else if (pair.equals("01")) {
                    result = result + "T";
                } 
                else if (pair.equals("10")) {
                    result = result + "C";
                } 
                else {
                    result = result + "G";
                }
            }

            System.out.println(result);
        }

        sc.close();
    }
}