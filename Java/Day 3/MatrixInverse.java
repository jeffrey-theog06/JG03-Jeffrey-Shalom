import java.util.Scanner;

public class MatrixInverse {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double arr[][] = new double[2][2];

        System.out.println("Enter 4 matrix elements:");

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                arr[i][j] = sc.nextDouble();
            }
        }

        double determinant = (arr[0][0] * arr[1][1])
                           - (arr[0][1] * arr[1][0]);

        if (determinant == 0) {
            System.out.println("Inverse does not exist.");
        }
        else {
            System.out.println("Inverse of matrix:");

            System.out.println(arr[1][1] / determinant + " "
                             + (-arr[0][1]) / determinant);

            System.out.println((-arr[1][0]) / determinant + " "
                             + arr[0][0] / determinant);
        }

        sc.close();
    }
}