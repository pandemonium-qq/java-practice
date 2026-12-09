public class sumOgDigits {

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
        System.out.println(sumOfDigitse(123));
        System.out.println(sumOfDigitse(7));
        System.out.println(sumOfDigitse(0));
        System.out.println(sumOfDigitse(1000));
        System.out.println(sumOfDigitse(999));
        System.out.println(sumOfDigitse(-123));

    }
}
