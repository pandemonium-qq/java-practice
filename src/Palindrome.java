import java.util.Locale;

public class Palindrome {

    public static boolean isPalindrome(String s) {
        for (int i = 0; i < s.length() / 2; i++) {
            if (s.charAt(i) != s.charAt(s.length() -1 -i) ) {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args){
        String first = "radar";
        System.out.println(isPalindrome(first.toLowerCase(Locale.ROOT)));
        String second = "abca";
        System.out.println(isPalindrome(second.toLowerCase(Locale.ROOT)));
        String third = "Level";
        System.out.println(isPalindrome(third.toLowerCase(Locale.ROOT)));
        String fourth = "";
        System.out.println(isPalindrome(fourth.toLowerCase(Locale.ROOT)));
        String fifth = "a";
        System.out.println(isPalindrome(fifth.toLowerCase(Locale.ROOT)));
        String sixth = "hello";
        System.out.println(isPalindrome(sixth.toLowerCase(Locale.ROOT)));
        String seventh = "abba";
        System.out.println(isPalindrome(seventh.toLowerCase(Locale.ROOT)));
    }

}