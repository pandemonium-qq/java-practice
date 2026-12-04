public class SecondMax {

    public static int findMax(int[] array) {
        int max = array[0];
        int max2 = Integer.MIN_VALUE;
        for (int i = 1; i < array.length; i++) {
            if (array[i] > max) {
                max = array[i];
            }
        }
        for (int i = 1; i < array.length; i++){
            if (array[i] < max && array[i] > max2) {
                max2 = array[i];
            }
        }
        return max2;
    }
    public static void main(String[] args) {
        int[] numbers = {42, 40, 15, 33, 22, 30, 34};
        System.out.println(findMax(numbers));
    }
}