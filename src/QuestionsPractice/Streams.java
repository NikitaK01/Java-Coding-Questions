package QuestionsPractice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Streams {
    public static void main(String[] args) {

//        DAY 1 – BASICS (Easy)

//        1. Print all even numbers from a list.
            List<Integer> list1 = List.of(3,4,7,2,5,4,35,7,4);
            List<Integer> r1 = list1.stream().filter(n->n%2==0).collect(Collectors.toList());
            System.out.println("even numbers from list : "+r1);

//        2. Count numbers > 10.
            List<Integer> list2 = new ArrayList<>(Arrays.asList(3,23,5,4,65,324,6564));
            long r2 = list2.stream().filter(n->n>10).count();
            System.out.println("count of numbers > 10 : "+r2);

//        3. Convert a list of strings to uppercase.
            List<String> list3 = List.of("test","case","of","strings");
            List<String> r3 = list3.stream().map(x->x.toUpperCase()).collect(Collectors.toList());
            System.out.println("to upper case : "+r3);

//        4. Filter names starting with A.
            List<String> list4 = List.of("Arya","Shivam","Rutvik","Pranjal","Abhi");
            List<String> r4 = list4.stream().filter(x->x.startsWith("A")).collect(Collectors.toList());
            System.out.println("names starting with A : "+r4 );

//        5. Find smallest number.
            List<Integer> list5 = List.of(3,6,2,65,3,1,8,0,3);
            int r5 = list5.stream().min(Integer::compareTo).get();
            System.out.println("smallest : "+r5);

    }
}
