public class asign {
    public static void main(String[] args) {
        int a = 0, b = 1, sum = 0;
        System.out.print("Fibonacci: ");
        for (int i = 0; i < 10; i++) {
            System.out.print(a + " ");
            sum += a;
            int temp = a + b;
            a = b;
            b = temp;
        }
        System.out.println("\nSum = " + sum);
    }
}
