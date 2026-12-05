public class IsPrime {
    public static boolean PrimeNumbers(int n) {
        if (n < 2) {
            return false;
        }
        for (int i = 2; i <= n /2; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        System.out.println(PrimeNumbers(1));
        System.out.println(PrimeNumbers(5));
        System.out.println(PrimeNumbers(-8));
        System.out.println(PrimeNumbers(-7));
        System.out.println(PrimeNumbers(17));
        System.out.println(PrimeNumbers(0));
        System.out.println(PrimeNumbers(25));
    }
}

