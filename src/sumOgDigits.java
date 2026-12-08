import java.util.Arrays;

public class sumOgDigits {
    private static Object revers;

    public static int sumOfDigitse(int n) {
        n = Math.abs(n);
        int sum = 0;
        while (n > 0) {
            sum += n % 10;
            n = n / 10;
        }
        return sum;
    }

    public static void main(String[] args) {
        System.out.println(sumOfDigitse(123));


    }
}
