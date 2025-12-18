import java.util.Arrays;

public class SelectionSort {
    public static void main(String[] args) {
        int[] arr = {3,1,5,4,2};
        System.out.println(Arrays.toString(selectionSort(arr)));
    }

    public static int[] selectionSort(int[] arr){
        for(int i=0; i<arr.length-1;i++){
            int last = arr.length-1-i;
            int maxIndex = getMaxIndex(arr, 0, last);
            arr = swap(arr,maxIndex,last);
        }
        return arr;
    }

    public static int getMaxIndex(int[] arr, int start, int last){
        int max = start;
        for(int i=start;i<=last;i++){
            if(arr[max] < arr[i]){
                max = i;
            }
        }
        return max;
    }

    public static int[] swap(int[] arr, int first, int second){
        int temp = arr[first];
        arr[first] = arr[second];
        arr[second] = temp;

        return arr;
    }
}
