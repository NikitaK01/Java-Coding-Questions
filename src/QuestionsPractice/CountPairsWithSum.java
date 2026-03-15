package QuestionsPractice;

import java.util.HashMap;
import java.util.Map;

public class CountPairsWithSum {
    public static void main(String[] args) {
        CountPairsWithSum c = new CountPairsWithSum();
        System.out.println("count = "+ c.count(new int[] {2,2,2,2}, 4));
        System.out.println("count = "+ c.countPairs(new int[] {2,2,2,2}, 4));
    }

    public int count(int[] arr, int sum){
        int count = 0;
        for(int i=0; i<arr.length; i++){
            for(int j=i+1; j<arr.length; j++){
                if(arr[i]+arr[j] == sum) count++;
            }
        }
        return count;
    }

    public int countPairs(int[] arr, int sum){
        Map<Integer,Integer> freq = new HashMap<>();
        int count = 0;

        for(int num : arr){
            int need = sum - num;

            if(freq.containsKey(need)){
                count += freq.get(need);
            }

            freq.put(num, freq.getOrDefault(num,0)+1);
        }

        return count;
    }


}
