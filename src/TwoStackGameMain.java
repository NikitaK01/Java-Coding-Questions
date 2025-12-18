    import java.io.*;
    import java.util.*;
    import java.util.stream.*;
import static java.util.stream.Collectors.joining;

     class TwoStackGameMain {


        /*
         * Complete the 'twoStacks' function below.
         *
         * The function is expected to return an INTEGER.
         * The function accepts following parameters:
         *  1. INTEGER maxSum
         *  2. INTEGER_ARRAY a
         *  3. INTEGER_ARRAY b
         */



        public static int twoStacks(int maxSum, int[] a, int[] b) {
            // Write your code here
            return helper(maxSum,a,b,0,0)-1;

        }

        private static int helper(int maxSum, int[] a, int[] b, int sum, int count){
            if(sum > maxSum){
                return count;
            }

            if(a.length== 0 || b.length == 0){
                return count;
            }

            int a1 = helper(maxSum, Arrays.copyOfRange(a,1, a.length),b,sum+a[0], count+1);

            int a2 = helper(maxSum, a, Arrays.copyOfRange(b,1,b.length),sum+b[0],count+1);

            return Math.max(a1,a2);

    }

        public static void main(String[] args) throws IOException {


                    int maxSum = 10;

                    int[] a = {4,2,4,6,1};

                    int[] b = {2,1,8,5};
                    int result = TwoStackGameMain.twoStacks(maxSum, a, b);
                    System.out.println("result: "+result);
        }
    }


