package streams.hard;

import streams.intermediate.dto.Employee;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Hard {
    public static void main(String[] args) {
        //Find most common first name among all employee names
        List<Employee> employees = Arrays.asList(
                new Employee(101, "John", "HR", 50000),
                new Employee(102, "Alice", "IT", 70000),
                new Employee(103, "Bob", "IT", 80000),
                new Employee(104, "David", "Finance", 60000),
                new Employee(105, "Elvish", "HR", 55000),
                new Employee(106, "Frank", "Finance", 23000),
                new Employee(107, "Ala", "Operations", 66000)
        );
        Map<Character, Long> map = employees.stream()
                .map(e -> e.getName().charAt(0))
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        Optional<Map.Entry<Character, Long>> max = map.entrySet().stream().max(Map.Entry.comparingByValue());

        System.out.println(map);
        System.out.println(max);

        //Given List of integers compute average of every 3-element sliding window
        List<Integer> input = Arrays.asList(4, 8, 15, 16, 23, 42);
        int window = 3;
        List<Double> averages = IntStream.range(0, input.size() - (window - 1))
                .mapToObj(i -> input.subList(i, i + window))
                .map(w -> w.stream()
                        .mapToInt(Integer::intValue)
                        .average()
                        .orElse(0.0)).toList();

        System.out.println("Moving Averages with sliding window of '" + window + "' is : " + averages);

        // Find longest word in sentence ignoring case and punctuation

        String sentence = "The quick brown fox jumped over the lazy dog";
        String s = Arrays.stream(sentence.toLowerCase()
                        .replaceAll("[^a-z\\s]", "")
                        .split(" "))
                .max(Comparator.comparing(String::length))
                .orElse("");
        System.out.println(s);

        //Find top 3 most frequent words in paragraph

        String paragraph = "Java is great. Java is object oriented. Java streams are powerful. and Java is fun";
        Map<String, Long> wordFrequencies = Arrays.stream(
                paragraph.toLowerCase()
                        .replaceAll("[^a-z\\s]", "")
                        .split(" ")
        ).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        List<Map.Entry<String, Long>> sorted = wordFrequencies.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .toList();
        System.out.println(sorted);

        List<Long> topFrequencies = sorted.stream()
                .map(Map.Entry::getValue)
                .distinct()
                .limit(3)
                .toList();
        System.out.println(topFrequencies);

        List<Map.Entry<String, Long>> ans = sorted.stream()
                .filter(e -> topFrequencies.contains(e.getValue()))
                .toList();
        System.out.println(ans);

        //Reverse all words in sentence
        String sentence1 = "Java streams are powerful";
        String collect = Arrays.stream(sentence1.split(" "))
                .map(word -> new StringBuilder(word).reverse().toString())
                .collect(Collectors.joining(" "));
        System.out.println(collect);

        //Reversing words without String Builder
        String collect1 = Arrays.stream(sentence1.split(" "))
                .map(word -> Arrays.stream(word.split(""))
                        .reduce("", (rev, ch) -> ch + rev)
                )
                .collect(Collectors.joining());
        System.out.println(collect1);

    }
}
