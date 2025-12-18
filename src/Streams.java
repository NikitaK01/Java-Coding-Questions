import javax.swing.text.html.Option;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Streams {

    public static void main(String[] args) {
//        String[] str = {"abc", "abcd", "sdfghn"};
//
//        Optional<String> len = Arrays.stream(str).max(Comparator.comparingInt(String::length));
//
//        System.out.println(len);
//
//        class Person{
//            private String name;
//            private int age;
//
//            public Person(String name, int age){
//                this.name = name;
//                this.age = age;
//            }
//
//            public int getAge(){
//                return this.age;
//            }
//        }
//
//        List<Person> persons = Arrays.asList(
//                new Person("Alice", 25),
//                new Person("Bob", 30),
//                new Person("Charlie", 35)
//        );
//
//        double avg = persons.stream().mapToInt(Person::getAge).average().orElse(0);
//
//        System.out.println(avg);

        List<Integer> arr = Arrays.asList(3,5,8,7,4,2,9);
        List<Integer> list = arr.stream().filter(n -> n%2==0).collect(Collectors.toList());
        System.out.println("even list: "+list);

        int max = arr.stream().max(Integer::compareTo).orElseThrow(()->new RuntimeException("Empty list"));
        System.out.println("max: "+max);

        List<Integer> reverse = arr.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
        System.out.println("reverse: "+reverse);

        int sum = arr.stream().reduce(0, (a,b)->a+b);
        System.out.println("sum: "+sum);

        double avg = arr.stream().mapToInt(Integer::intValue).average().orElse(0.0);
        System.out.println(avg);

        int[] array = {3,6,8,4,7,3,2,8};

        int thirdLargest = Arrays.stream(array).boxed().sorted(Comparator.reverseOrder()).skip(2).findFirst().orElse(-1);
        System.out.println("third largest: "+thirdLargest);

        int product = arr.stream().reduce(1,(a,b)->a*b);
        System.out.println("product = "+product);

        int squareSum = arr.stream().filter(a->a%2==0).reduce(0,(a,b)->a+(b*b));
        System.out.println("sum of even number squares: "+squareSum);

        //-----------------------------------------------------------------------------------------------------------------

        List<String> str = Arrays.asList("abc","afg","sf","arefdgfdbf","abg","afg","abc","aba");
        String x = "ab";
        long ab = str.stream().filter(a -> a.startsWith(x)).count();
        System.out.println("has prefix: "+ab);

        List<String> upper = str.stream().map(s -> s.toUpperCase()).collect(Collectors.toList());
        System.out.println("uppercase: "+upper);

        boolean match = str.stream().anyMatch(a -> a.length()>2);
        System.out.println("list contains string with length less than 2: "+match);

        Set<String> duplicates = str.stream().filter(s->Collections.frequency(str,s)>1).collect(Collectors.toSet());
        System.out.println("duplicate strings in list: "+duplicates);

        Map<Integer, List<String>> group = str.stream().collect(Collectors.groupingBy(String::length));
        System.out.println("grouping strings by length: "+group);

        //Loops in and creates new strings
        String st = str.stream().reduce("",(a,b)->a+b);
        System.out.println("concat using reduce: "+st);

        //internally uses StringBuilder
        String concat = str.stream().collect(Collectors.joining());
        System.out.println("concat using joining: "+concat);

        String maxLen = str.stream().max(Comparator.comparingInt(String::length)).orElse("");
        System.out.println("max length string is: "+maxLen);

        Map<String,Integer> l = str.stream().collect(Collectors.toMap(w->w,String::length,(existing,replace)->replace));
        System.out.println("List to map: "+l);

        Map<Character, List<String>> char0 = str.stream().collect(Collectors.groupingBy(w -> w.charAt(0)));
        System.out.println(char0);

        List<String> reverseWords = str.stream().map(w -> new StringBuilder(w).reverse().toString()).collect(Collectors.toList());
        System.out.println("reverse words of list: "+reverseWords);

        List<String> palindromes = str.stream().filter(w -> w.equals(new StringBuilder(w).reverse().toString())).collect(Collectors.toList());
        System.out.println("palindromes in list: "+palindromes);

        Map<Boolean, List<String>> partitioned = str.stream()
                .collect(Collectors.partitioningBy(
                        word -> word.equalsIgnoreCase(new StringBuilder(word).reverse().toString())
                ));

        System.out.println("Palindromes: " + partitioned.get(true));
        System.out.println("Non-palindromes: " + partitioned.get(false));


        String sentence = "def sdf ertyhgbfd ergthyjghjkcvbggfd";
        String word = Arrays.stream(sentence.split("\\s+")).max(Comparator.comparingInt(String::length)).orElse("");
        System.out.println("Longest word in senetence: "+word);

        Map<Character,Long> charFrequency =  sentence.chars().mapToObj(c -> (char)c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        charFrequency.forEach((ch, count) ->
                System.out.println(ch + " -> " + count)
        );

        List<String> str1 = Arrays.asList("abc","afg",null,"sf","arefdgfdbf",null,"abg","afg",null,"abc");

        List<String> nonNull = str1.stream().filter(Objects::nonNull).collect(Collectors.toList());
        System.out.println("non null list: "+nonNull);
        //---------------------------------------------------------------------------------------------------------------------

        List<List<Integer>> nestedList = Arrays.asList(
                Arrays.asList(3,6,8),
                Arrays.asList(9,4,0),
                Arrays.asList(1,2)
        );
        List<Integer> nested = nestedList.stream()
                .flatMap(List::stream).collect(Collectors.toList());
        System.out.println(nested);

        List<String> list1 = Arrays.asList("apple", "banana", "cherry", "mango");
        List<String> list2 = Arrays.asList("banana", "grape", "mango", "kiwi");

        List<String> common = list1.stream()
                .filter(list2::contains)
                .collect(Collectors.toList());

        System.out.println("Common elements: " + common);


        //----------------------------------------------------------------------------------------------------------------------

        Map<String,Integer> map = new HashMap<String, Integer>();
        map.put("apple",14);
        map.put("mango",5);
        map.put("grape",19);

        List<String> fruits = map.entrySet().stream().map(e -> e.getKey()+"="+e.getValue()).collect(Collectors.toList());
        System.out.println("key = value "+fruits);

        Map<String,Integer> filterValues = map.entrySet().stream().filter(e -> e.getValue()>10).collect(Collectors.toMap(Map.Entry::getKey,Map.Entry::getValue));
        System.out.println("filter values in map: "+filterValues);
    }
}
