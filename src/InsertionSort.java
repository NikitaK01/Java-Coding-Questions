import java.util.Arrays;

public class InsertionSort extends SelectionSort{
    public static void main(String[] args) {
        System.out.println(Arrays.toString(insertionSort(new int[]{5,3,4,2,1})));
    }

    public static int[] insertionSort(int[] arr){
        for(int i=0; i<arr.length-1; i++){
            for(int j=i+1; j>0; j--){
                if(arr[j]<arr[j-1]){
                    int temp = arr[j];
                    arr[j]= arr[j-1];
                    arr[j-1] = temp;
                }else{
                    break;
                }
            }
        }
        return arr;
    }


}
