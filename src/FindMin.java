public class FindMin{

        public static int findMin(int [] array) {
            int min = array[0];

            for(int i =1; i< array.length;i++){
                if(min > array[i]){
                    min = array[i];
                }
            }
            return min;
        }
        public static void main(String[] args) {
            int[] numbers = {4, 1, 15, 16, 23, 42};
            System.out.println(findMin(numbers));
        }
    }

