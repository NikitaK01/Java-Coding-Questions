package QuestionsPractice;

import java.util.Arrays;

public class RotateArray {

    public static void main(String[] args) {
        int[] arr = {3,4,6,6,8,9,3,5};
        System.out.println(Arrays.toString(rotateArray(arr,3)));
        System.out.println(Arrays.toString(rotate(arr,3)));
    }

    //brute force
    public static int[] rotateArray(int[] arr, int k){
        for(int i = 0; i<k; i++){
            int temp = arr[arr.length-1];
            for(int j=arr.length-1; j>0; j--){
                arr[j] = arr[j-1];
            }
            arr[0] = temp;
        }
        return arr;
    }

    //reversal
    public static int[] rotate(int[] nums, int k) {
        k = k%nums.length;
        nums = reverse(nums, 0, nums.length-1);
        nums = reverse(nums, 0, k-1);
        nums = reverse(nums, k, nums.length-1);

        return nums;
    }

    public static int[] reverse(int[] nums, int start, int end){
        while(start <= end){
            int temp = nums[end];
            nums[end] = nums[start];
            nums[start] = temp;
            start++;
            end--;
        }
        return nums;
    }
}
