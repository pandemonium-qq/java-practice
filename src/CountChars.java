
public class CountChars {
    public static int  countChar(String s, char c){
        int result = 0;
        for(int i = 0; i < s.length();i++){
            if(s.charAt(i) == c){
                result++;
            }
        }
        return result;
    }
    public static void main(String[] args) {
        System.out.println(countChar("banana", 'a')); // 3
        System.out.println(countChar("Banana", 'B')); // 1
        System.out.println(countChar("Banana", 'z')); // 0
        System.out.println(countChar("", 'z')); // 0
        System.out.println(countChar("zabuza", 'z')); // 2
        System.out.println(countChar("Banana", 'b')); // 0, регистр важен
    }
}
