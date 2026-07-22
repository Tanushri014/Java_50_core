package moduleseven;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/*Q50

Given

List<Employee>

Use Streams to

Filter salary > 50000
Sort by salary
Sort by name
Find highest salary
Count employees
Convert names to uppercase
Group by department
 */class Employee {

    int id;
    String name;
    double salary;
    String department;

    Employee(int id, String name, double salary, String department) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.department = department;
    }

    @Override
    public String toString() {
        return id + " " + name + " " + salary + " " + department;
    }
}
public class Question50 {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
        new Employee(1, "Radha", 60000, "IT"),
        new Employee(2, "Neha", 45000, "HR"),
        new Employee(3, "Amit", 70000, "IT"),
        new Employee(4, "Priya", 55000, "Finance"),
        new Employee(5, "Rahul", 40000, "HR")
);


employees.stream().filter(s->s.salary>50000).forEach(System.out::println);


employees.stream()
        .sorted(Comparator.comparingDouble(e -> e.salary))
        .forEach(System.out::println);


        Employee highest = employees.stream()
        .max(Comparator.comparingDouble(e -> e.salary))
        .get();

System.out.println(highest);



long count = employees.stream().count();

System.out.println(count);


employees.stream()
        .map(e -> e.name.toUpperCase())
        .forEach(System.out::println);


        Map<String, List<Employee>> map =
        employees.stream()
                 .collect(Collectors.groupingBy(e -> e.department));

System.out.println(map);
    }
}
