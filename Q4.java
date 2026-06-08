public class Q4 {
    public static void main(String[] args) {
        int limit = 20;
        int counter = 0;
        int power = 2;
        for (int i = 0; i < limit; i += 2) {
            System.out.print(counter + "," + power + ",");
            counter++;
            power *= 2;
        }
    }
}