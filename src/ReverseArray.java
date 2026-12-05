import java.util.Locale;
import java.util.Arrays;

public class ReverseArray {

    public static void reverse(int[] array) {

        for (int i = 0; i < array.length / 2; i++) {
            int j = array.length - i - 1;
            int temp = array[i];
            array[i] = array[j];
            array[j] = temp;
        }


    }

    public static void main(String[] args) {
        int[] array = {};
        System.out.println(Arrays.toString(array));
        reverse(array);
        System.out.println(Arrays.toString(array));
    }
}