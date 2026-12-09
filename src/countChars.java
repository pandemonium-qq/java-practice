import java.util.Locale;

public class countChars {
    public static int  countChar(String s, char c){
        if(s.equals(0)){
            return 0;
        }
        if(c == 0){
            return 0;
        }
        int result = 0;
        for(int i = 0; i < s.length();i++){
            if(s.charAt(i) == c){
                result+= 1;
            }
        }
        return result;
    }
    public static void main(String[] args) {
        System.out.println(countChar("banana".toLowerCase(Locale.ROOT), 'a'));
        System.out.println(countChar("Banana".toLowerCase(Locale.ROOT), 'b'));
        System.out.println(countChar("Banana".toLowerCase(Locale.ROOT), 'z'));
        System.out.println(countChar("".toLowerCase(Locale.ROOT), 'z'));
        System.out.println(countChar("zabuza".toLowerCase(Locale.ROOT), 'z'));
    }
}
