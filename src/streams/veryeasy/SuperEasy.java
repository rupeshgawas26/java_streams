package streams.veryeasy;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class SuperEasy {
    public static void main(String[] args) {
        //method 1
        List<String> names= Arrays.asList("alice","bob");
        Stream<String> stream=names.stream();

        //method2
        String[] arr ={"java","python","c++"};
        Stream<String> stream1=Arrays.stream(arr);

        //method3
        Stream<Integer> stream2=Stream.of(1,2,3);

        //method4
        Stream<Double> limit=Stream.generate(Math::random).limit(5);

        // Filter - even numbers
        List<Integer> numbers=Arrays.asList(1,2,3,4,5,6,7,8,9,10);

        List<Integer> even=numbers.stream()
                .filter(n->n%2==0)
                .collect(Collectors.toList());
        System.out.println(even);

        // Map - square numbers
        List<Integer> squares=numbers.stream()
                .map(n->n*n)
                .collect(Collectors.toList());
        System.out.println(squares);

        // Filter & map - square even numbers
        List<Integer> evenSquares=numbers.stream()
                .filter(n->n%2==0)
                .map(n->n*n)
                .collect(Collectors.toList());
        System.out.println(evenSquares);

        // Find first number greater than 5
        Optional<Integer> greaterThanFiveFirst=numbers.stream()
                .filter(n->n>5)
                .findFirst();
        System.out.println("First number greater than 5 : "+greaterThanFiveFirst.orElse(null));

        // Count how many number are greater than 5 in list
        long countGreaterThanFive=numbers.stream()
                .filter(n->n>5)
                .count();
        System.out.println("Numbers greater than 5 : "+countGreaterThanFive);

        // Reduce - calculate sum
        long sum=numbers.stream()
                .reduce(0, Integer::sum);
        long product=numbers.stream()
                .reduce(1,(a,b)->a*b);
        System.out.println("Product of all elements :"+product);

        // Filter - Reduce - calculate sum
        long evenSum=numbers.stream()
                .filter(n->n%2==0)
                .reduce(0, Integer::sum);
        System.out.println("Sum of all even elements : "+evenSum);

        // Reduce - Find Max
        int max=numbers.stream()
                .reduce(0, (a,b)->Math.max(a,b));
        System.out.println("Max of all elements : "+max);

        // Map - Reduce
        int sumSquares=numbers.stream()
                .map(n->n*n)
                .reduce(0, (a,b)->a+b);
        System.out.println("Sum of all Squares : "+sumSquares);


    }
}
