import java.util.HashMap;
import java.util.Map;

public class SlidingWindow {

//    Type 1
    public static int maxSumOfKElements(int[] arr, int k){
       return maxSumOfKElements_helper(arr ,0,k-1,  0);
    }

    private static int maxSumOfKElements_helper(int[] arr,int s, int e, int sum){
        int val = 0;
        if(e == arr.length) {
            return sum;
        }
        for(int i=s; i<=e; i++){
            val += arr[i];
        }
        return maxSumOfKElements_helper(arr,s+1, e+1, Math.max(val,sum));
    }

    // find max length of subarray with sum less than equal to k
    public static int fun1(int[] arr, int k){
        int sum=0, s=0, e=0, maxLen=0;
        while(e < arr.length-1){
            sum += arr[e];

            if(sum > k){
                sum -= arr[s];
                s++;
            }

            if(sum <= k){
                maxLen = Math.max(maxLen, e-s+1);
            }

            e++;
        }
        return maxLen;
    }

//    private static int helper1(int[] arr, int k, int s, int e, int len){
//
//        if(e == arr.length) return len;
//        int sum = 0, l=0;
//        while(e)
//
//        return len;
//    }

//  maximum points we can obtain from k cards
    public static int fun2(int[] arr, int k){
        return helper2(arr, k, 0, k-1, 0);
    }

    private static int helper2(int[] arr, int k, int s, int e, int maxSum){
        if(e == arr.length) return maxSum;
        int sum=0;
        for(int i=s; i<=e; i++){
            sum += arr[i];
        }
        return helper2(arr,k,s+1, e+1, Math.max(maxSum,sum));
    }

//    https://leetcode.com/problems/maximum-points-you-can-obtain-from-cards/
    public static int maxScore(int[] cardPoints, int k) {
        int left = 0, right = 0, maxSum = 0;

        for(int i=0; i<=k-1; i++){
            left += cardPoints[i];
        }

        maxSum = left;

        for(int i=k-1, j=cardPoints.length-1; i>0; i--,j--){
            left = left-cardPoints[i];
            right = right + cardPoints[j];
            maxSum = Math.max(maxSum, left+right);
        }
        return maxSum;
    }

    // longest substring without repeating character
    public static String longestSubString(String str){
        return "";
    }

    public static int findMaxConsecutiveOnes(int[] nums) {
        int start = 0, end=0, maxLen=0;
        while(end < nums.length){
            if(nums[end] == 0){
                start=end;
                start++;
            }
            else {
                maxLen = Math.max(maxLen, end - start + 1);
            }
            end++;
        }
        return maxLen;
    }

//    https://leetcode.com/problems/fruit-into-baskets/
    public static int totalFruit(int[] fruits) {
        Map<Integer,Integer> map = new HashMap<>();
        int start = 0, end = 0, maxCount = 0;
        while(end < fruits.length){
            map.put(fruits[end], map.getOrDefault(fruits[end], 0)+1);
            if(map.size() > 2){
                while(map.size() > 2){
                    map.put(fruits[start],map.get(fruits[start])-1);
                    if(map.get(fruits[start])==0){
                        map.remove(fruits[start]);
                    }
                    start++;
                }
            }
            maxCount = Math.max(maxCount,end-start+1);
            end++;
        }
        return maxCount;
    }

    public static int longestSubstringDistinct(String str, int k) {
        Map<Character,Integer> map = new HashMap<>();
        int start = 0, end = 0, maxCount = 0;
        while(end < str.length()){
            map.put(str.charAt(end), map.getOrDefault(str.charAt(end), 0)+1);
            if(map.size() > k){
                    map.put(str.charAt(start),map.get(str.charAt(start))-1);
                    if(map.get(str.charAt(start))==0){
                        map.remove(str.charAt(start));
                    }
                    start++;

            }
            maxCount = Math.max(maxCount,end-start+1);
            end++;
        }
        return maxCount;
    }

    public static void main(String[] args) {
        int[] arr = {6,2,3,4,7,2,1,7,1};

        System.out.println(maxSumOfKElements(arr,4));
        System.out.println(fun1(arr, 14));
        System.out.println(fun2(arr, 2));
        System.out.println(maxScore(arr,4));
        System.out.println(longestSubString("abb"));
        System.out.println(findMaxConsecutiveOnes(new int[] {1,1,0,0,0,1,1,1}));
        System.out.println(totalFruit(new int[] {3,3,3,1,2,1,1,2,3,3,4}));
        System.out.println(longestSubstringDistinct("aabbabccd",3));
    }

}
