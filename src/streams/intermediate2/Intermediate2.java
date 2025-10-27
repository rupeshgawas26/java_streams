package streams.intermediate2;

import streams.intermediate.dto.Employee;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Intermediate2 {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee(101, "John", "HR", 50000),
                new Employee(102, "Alice", "IT", 70000),
                new Employee(103, "Bob", "IT", 80000),
                new Employee(104, "David", "Finance", 60000),
                new Employee(105, "Elvish", "HR", 55000),
                new Employee(106, "Frank", "Finance", 23000),
                new Employee(107, "Ala", "Operations", 66000)
        );
        //Find Highest paid salaries in each department
        Map<String, Optional<Employee>> collect = employees.stream().
                collect(Collectors.groupingBy(Employee::getDepartment, Collectors.maxBy(Comparator.comparing(Employee::getSalary))));
        System.out.println(collect);

        //Find all departments with more than 1 employee, Note: Below 2 statements can be combined
        Map<String, Long> map = employees.stream().
                collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));
        System.out.println(map);
        List<String> list = map.entrySet().stream().filter(e -> e.getValue() > 1).map(Map.Entry::getKey).toList();
        System.out.println(list);

        // Find department with Highest average salary,Note: Below 2 statements can be combined

        Map<String, Double> avgSalaries = employees.stream().
                collect(Collectors.groupingBy(Employee::getDepartment, Collectors.averagingDouble(Employee::getSalary)));
        System.out.println(avgSalaries);

        Map.Entry<String, Double> ans = avgSalaries.entrySet().stream().
                max(Map.Entry.comparingByValue())
                .orElseThrow();
        System.out.println(ans);

        // Find most frequent character in a String

        String para = "banana";
        Stream<Character> chars = para.chars().mapToObj(c -> (char) c);
        Map<Character, Long> frequencies = chars.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(frequencies);
        Map.Entry<Character, Long> stringLongEntry = frequencies.entrySet().stream().
                max(Map.Entry.comparingByValue()).orElseThrow();
        System.out.println(stringLongEntry);

        //find first non-repeating character in string

        String str = "swiss";
        Optional<Map.Entry<Character, Long>> first = str.chars().mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet()
                .stream()
                .filter(entry -> entry.getValue() == 1)
                .findFirst();
        System.out.println(first);

    }
}
