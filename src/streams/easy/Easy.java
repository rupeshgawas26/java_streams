package streams.easy;

import java.util.*;
import java.util.stream.Collectors;

public class Easy {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(5, 7, 3, 8, 6, 7, 8, 2);
        Set<Integer> set = numbers.stream()
                .collect(Collectors.toSet());
        System.out.println("Set of Integers: "+set);

        // distinct
        List<Integer> unique = numbers.stream()
                .distinct()
                .toList();
        System.out.println("Distinct Integers are : " + unique);

        // Average-Note: average,min,max only operates on primitive(int) types
        double avg = numbers.stream()
                .mapToInt(Integer::intValue)
                .average()
                .orElse(0.0);
        System.out.println("Average of numbers : " + avg);


        // Sort list of integers in ascending or descending orders
        List<Integer> sorted = numbers.stream()
                .sorted()
                .toList();
        System.out.println("Sorted list of Integers : "+ sorted) ;

        // Reverse sort distinct integers
        List<Integer> reverseSorted = numbers.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .toList();
        System.out.println("Reverse Sorted list of Integers : "+ reverseSorted) ;

        //No of fruits starting with A

        List<String> fruits=Arrays.asList("Apple","Banana","Avocado","Mango","Apricot");
        long aFruits=fruits.stream()
                .filter(fr->fr.startsWith("A"))
                .count();
        System.out.println("No of Fruits starting with A : "+ aFruits) ;

        //Join All string separated by comma
        String joined=fruits.stream()
                .collect(Collectors.joining(",","[","]"));
        System.out.println("All fruits joined : "+joined);

        // All Match - check if all elements match a condition
        List<Integer> numbers1 = Arrays.asList(5, 7, -3, 8, 6, 7, 8, 2);

        boolean allMatch=numbers.stream()
                .allMatch(n->n>0);
        boolean allMatch1=numbers1.stream()
                .allMatch(n->n>0);
        System.out.println("All Match results : "+ allMatch+ " "+ allMatch1);

        // Any Match - check if any element match a condition
        boolean anyMatch=numbers.stream()
                .anyMatch(n->n%3==0);
        System.out.println("Any Match results : "+ anyMatch);

        // Flatten list of list
        List<List<Integer>> lol=Arrays.asList(
                Arrays.asList(1,2),
                Arrays.asList(3,4)
        );
        List<Integer> flattened=lol.stream()
                .flatMap(List::stream)
                .toList();
        System.out.println("Flattened List of List: "+flattened);

        //First non-empty String of list
        List<String> strings=Arrays.asList("","","Hello","hey","");
        Optional<String> firstNonEmpty=strings.stream()
                .filter(s->!s.isEmpty())
                .findFirst();
        System.out.println("First Non Empty String: "+firstNonEmpty.orElse(null));

        //Second-highest number in String
        Optional<Integer> secondHighest=numbers.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst();
        System.out.println("Second highest Integer : "+secondHighest.orElse(null));

    }
}
