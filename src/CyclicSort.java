import java.util.Arrays;

public class CyclicSort {
    public static void main(String[] args) {
        System.out.println(Arrays.toString(cyclicSort(new int[]{5,3,2,4,1})));
    }

    public static int[] cyclicSort(int[] arr){
        int i = 0;
        while(i < arr.length){
            int correctIndex = arr[i] - 1;
            if(i != correctIndex){
                int temp = arr[i];
                arr[i] = arr[correctIndex];
                arr[correctIndex] = temp;
            }else{
                i++;
            }
        }
        return arr;
    }
}
