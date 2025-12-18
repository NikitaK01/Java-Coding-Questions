package QuestionsPractice;

import java.util.Arrays;
import java.util.Collections;
public class MaxMinElement {

    public static void main(String[] args) {
        int[] arr = {4,5,7,3,6,8,9};
        System.out.println(max(arr));
        System.out.println(min(arr));
        System.out.println(secondLargestStreams(arr));
    }

    public static int max(int[] arr){
        int max = Integer.MIN_VALUE;
        for(int n: arr){
            max = n > max ? n : max;
        }
        return max;
    }

    public static int min(int[] arr){
        int min = Integer.MAX_VALUE;
        for(int n: arr){
            min = n < min ? n : min;
        }
        return min;
    }

    public static int streamsMax(int[] arr){
        int max = Arrays.stream(arr).max().getAsInt();
        return max;
    }

    public static int streamsMin(int[] arr){
        int min = Arrays.stream(arr).min().getAsInt();
        return min;
    }

    public static int secondLargestStreams(int[] arr){
        int second = Arrays.stream(arr).distinct().boxed().sorted(Collections.reverseOrder()).skip(1).findFirst().orElseThrow(()->new RuntimeException("exception"));
        return second;
    }
}
