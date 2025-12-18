import java.util.*;
class Solution {
    public static void main(String[] args) {
        System.out.println(findDisappearedNumbers(new int[]{4,3,2,7,8,2,3,1}));
    }
    public static List<Integer> findDisappearedNumbers(int[] nums) {
        List<Integer> list= new ArrayList<>();
        int i =0;
        while(i < nums.length){
            int correct = nums[i]-1;
            if(i != correct){
                int temp = nums[i];
                nums[i] = nums[correct];
                nums[correct] = temp;
            }else{
                i++;
            }
        }
        System.out.println(Arrays.toString(nums));
        for(int j=0; j<nums.length; j++){
            if(j != nums[j]-1){
                list.add(j);
            }
        }
        return list;
    }
}
