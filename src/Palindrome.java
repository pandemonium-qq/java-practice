public class Palindrome {

    public static boolean Palindrome(String s) {
        for (int i = 0; i < s.length() / 2; i++) {
            if (s.charAt(i) != s.charAt(s.length() -1 -i) ) {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args){
        String first = "radar";
        System.out.println(Palindrome(first));
        String second = "hello";
        System.out.println(Palindrome(second));
        String third = "";
        System.out.println(Palindrome(third));
    }

}