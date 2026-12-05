public class IsPrime {
    public static boolean IsPriming(int n) {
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
        int n = -7;
        System.out.println(IsPriming(n));
    }
}

