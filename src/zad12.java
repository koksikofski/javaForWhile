public class zad12 {
    public static void main(String[] args) {
        int i1 = 1;
        int i2 = 30;
        int end = 30;
        double sum = 0;
        
        while (i1 <= end) {
            sum = sum + (i1 / i2);
            i1++;
            i2--;
        }

        System.out.println(sum);
    }
}
