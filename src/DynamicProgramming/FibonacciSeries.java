package DynamicProgramming;

import java.util.Arrays;

public class FibonacciSeries {
    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.fibo(10, new int[10+1]));
        System.out.println(s.fiboTable(10));
    }
}

class Solution{
    public int fibo(int n, int[] arr){
        if(n <= 1) return n;
        if(arr[n] != 0) return arr[n];
        return arr[n] = fibo(n-1, arr) + fibo(n-2, arr);
    }

    public int fiboTable(int n){
        int[] arr = new int[n+1];
        arr[0] = 0;
        arr[1] = 1;

        for(int i=2; i<=n; i++){
            arr[i] = arr[i-1] + arr[i-2];
        }

        return arr[n];
    }
}
