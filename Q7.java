public class Q7 {
    public static void main(String[] args) {
        int limit = 10;
        long fact = 1;
        for (int i = 1; i <= limit; i++) {
            fact *= i;
            System.out.print((i * 2) + "," + fact + ",");
        }
    }
}