import java.util.*;

public class ArrayPractice {

//    Find largest / smallest element in array
    public int max(int[] arr){
        int max=Integer.MIN_VALUE;
        for(int num : arr){
            max = max>num ? max : num;
        }

        max = Arrays.stream(arr).max().getAsInt();

        return max;
    }

//    Reverse an array in-place
    public int[] reverse(int[] arr){
        for(int i=0, j=arr.length-1; i<arr.length/2; i++, j--){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }

        return arr;
    }

//    Find the second largest and second smallest element
    public int secondLargest(int[] arr){
        int max = Integer.MIN_VALUE, prevMax = Integer.MIN_VALUE;
        for(int n : arr){
            if(n > max){
                prevMax = max;
                max = n;
            }
        }

        int secondLargest = Arrays.stream(arr)
                .distinct()
                .boxed()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .orElseThrow();


        return prevMax;
    }

//    Find missing number in a range [1..n]
    public int missingNumber(int[] arr){
        if (arr == null || arr.length == 0)
            throw new IllegalArgumentException("Array must not be empty");

        int n = arr.length + 1;  // since one number is missing
        int expectedSum = n * (n + 1) / 2;
        int actualSum = 0;

        for (int num : arr)
            actualSum += num;

        return expectedSum - actualSum;
    }

//    Remove duplicates from sorted array
    public int removeDuplicates(int[] arr){
        int start = 0, end = 1;
        while(end < arr.length){
            if(arr[start] != arr[end]){
                start++;
                arr[start] = arr[end];
            }
            end++;
        }
        return start+1;
    }

    //merge 2 sorted arrays
    public int[] mergeSortedArrays(int[] nums1, int m, int[] nums2, int n){
        int p1 = m-1, p2 = n-1, end = m+n-1;

        while(p2 >= 0){
            if(p1 >= 0 && nums1[p1] > nums2[p2]){
                nums1[end] = nums1[p1];
                p1--;
            }else{
                nums1[end] = nums2[p2];
                p2--;
            }
            end--;
        }

        return nums1;
    }

    //count the number of pairs of sum=k in an unsorted array
    public int numberOfPairs(int[] arr, int sum){
        int pairs = 0;
        for(int i = 0; i<arr.length; i++){
            for(int j=i+1; j<arr.length; j++){
                if(arr[i]+arr[j] == sum) pairs++;
            }
        }
        return pairs;
    }

    //check if an array is palindrome
    public boolean isArrayPalindrome(int[] nums){
        if (nums == null || nums.length <= 1) return true;

        int start = 0, end = nums.length - 1;
        while(start < end){
            if(nums[start] != nums[end]) return false;
            start++; end--;
        }
        return true;
    }

    //difference between 2 arrays
    public List<List<Integer>> difference(int[] nums1, int[] nums2){
        HashSet<Integer> set1 = new HashSet<>();
        HashSet<Integer> set2 = new HashSet<>();

        for(int n: nums1){
            set1.add(n);
        }

        for(int n: nums2){
            set2.add(n);
        }
        
        set1.removeAll(set2);
        set2.removeAll(set1);

        List<List<Integer>> result = new ArrayList<>();

        result.add(new ArrayList<>(set1));
        result.add(new ArrayList<>(set2));

        return result;

    }


    public static void main(String[] args) {
        ArrayPractice ap = new ArrayPractice();
        System.out.println("max = " + ap.max(new int[] {6,4,3,2,6,7,3,-1,6,0}));
        System.out.println("reverse = " + Arrays.toString(ap.reverse(new int[] {1,2,3,4,5,6,7,8,9})));
        System.out.println("Second largest = "+ ap.secondLargest(new int[] {5,3,5,3,2,6}));
        System.out.println("missing number from range = "+ap.missingNumber(new int[] {1,2,3,4,5,6,7,9}));
        System.out.println("remove duplicates = "+ ap.removeDuplicates(new int[] {1,2,2,3,4,4,4,5,6,6}));
        System.out.println("Merge sorted arrays : "+ Arrays.toString(ap.mergeSortedArrays(new int[] {4,5,6,0,0,0}, 3, new int[] {1,2,4}, 3)));
        System.out.println("Is palindrome : " + ap.isArrayPalindrome(new int[] {1,2,3,42,1}));
    }
}
