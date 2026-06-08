public class Q5 {
    public static void main(String[] args) {
        int limit = 10;
        int pos = 0;
        int neg = -1;
        for (int i = 0; i < limit; i++) {
            System.out.print(pos + "," + neg + ",");
            pos++;
            neg -= 3;
        }
    }
}
