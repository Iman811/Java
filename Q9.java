import java.util.Scanner;
public class Q9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        double sum = 0;
        long fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
            sum += 1.0 / fact;
        }
        System.out.println("Sum = " + sum);
    }
}