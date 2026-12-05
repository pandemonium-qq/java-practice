public class SecondMax {

    public static int findSecondMax(int[] array) {
        if (array.length < 2) {
            throw new IllegalArgumentException("Нужно минимум два элемента");
        }
        int max = array[0];
        int max2 = Integer.MIN_VALUE;
        for (int i = 0; i < array.length; i++) {
            if (array[i] > max) {
                max = array[i];
            }
        }
        for (int i = 0; i < array.length; i++){
            if (array[i] < max && array[i] > max2) {
                max2 = array[i];
            }
        }
        return max2;
    }
    public static void main(String[] args) {
        int[] numbers = {30, 52, 8};
        System.out.println(findSecondMax(numbers));
    }
}