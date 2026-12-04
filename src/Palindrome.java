import java.util.Locale;

public class Palindrome {

    public static boolean Palindrome(String s) {
        for (int i = 0; i < s.length() / 2; i++) {
            if (s.charAt(i) != s.charAt(s.length() -1 -i) ) {
                return false;
            } else if (s.charAt(i) != s.charAt(s.length() -1 -i)){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args){
        String first = "radar";
        System.out.println(Palindrome(first.toLowerCase(Locale.ROOT)));
        String second = "abca";
        System.out.println(Palindrome(second.toLowerCase(Locale.ROOT)));
        String third = "Level";
        System.out.println(Palindrome(third.toLowerCase(Locale.ROOT)));
        String fourth = "";
        System.out.println(Palindrome(fourth.toLowerCase(Locale.ROOT)));
        String fifth = "a";
        System.out.println(Palindrome(fifth.toLowerCase(Locale.ROOT)));
        String sixth = "hello";
        System.out.println(Palindrome(sixth.toLowerCase(Locale.ROOT)));
        String seventh = "abba";
        System.out.println(Palindrome(seventh.toLowerCase(Locale.ROOT)));
    }

}