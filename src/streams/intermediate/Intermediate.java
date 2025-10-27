package streams.intermediate;

import streams.intermediate.dto.Employee;
import streams.intermediate.dto.Person;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Intermediate {
    public static void main(String[] args) {
        // Sort Employee based on salaries
        List<Employee> employees = Arrays.asList(
                new Employee(101, "John", "HR", 50000),
                new Employee(102, "Alice", "IT", 70000),
                new Employee(103, "Bob", "IT", 80000),
                new Employee(104, "David", "Finance", 60000),
                new Employee(105, "Elvish", "HR", 55000)
        );

        List<Employee> ascendingSalary = employees.stream()
                .sorted(Comparator.comparing(Employee::getSalary))
                .toList();
        System.out.println(ascendingSalary);

        List<Employee> descendingSalary = employees.stream()
                .sorted(Comparator.comparing(Employee::getSalary).reversed())
                .toList();
        System.out.println(descendingSalary);

        //calculate average age on list of persons
        List<Person> persons = Arrays.asList(new Person("Alice", 25),
                new Person("Bob", 30),
                new Person("Charlie", 28),
                new Person("David", 35));

        double avgAge = persons.stream()
                .mapToInt(Person::getAge)
                .average()
                .orElse(0.0);
        System.out.println("Average age on persons is: " + avgAge);

        //partition numbers into even and odd lists
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        Map<Boolean, List<Integer>> map = numbers.stream()
                .collect(Collectors.partitioningBy(n -> n % 2 == 0));

        System.out.println("Even numbers: " + map.get(true));
        System.out.println("Odd numbers: " + map.get(false));

        // Grouping - Group List of words by their length
        List<String> words = Arrays.asList("Apple", "Banana", "Camel", "Donkey", "Elephant");
        Map<Integer, List<String>> output = words.stream()
                .collect(Collectors.groupingBy(String::length));
        System.out.println(output);

        // Count frequency of each element in List
        List<String> zoo = Arrays.asList("Apple", "Banana", "Camel", "Donkey", "Elephant", "Camel", "Camel", "Banana");
        Map<String, Long> frequencies = zoo.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(frequencies);

        //Group employee by department and calculate average salary
        Map<String, Double> departmentSalary = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.averagingDouble(Employee::getSalary)));
        System.out.println(departmentSalary);


    }
}
