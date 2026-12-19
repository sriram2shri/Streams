package InterviewQuestions.Intermediate;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.stream.Collectors;

import InterviewQuestions.Intermediate.dto.Employee;

public class HighestAverageSalaryDept {
    public static void main(String[]args){
        List<Employee> employees = Arrays.asList(
            new Employee(101,"John","HR",50000),
            new Employee(102,"Alice","IT",70000),
            new Employee(103,"Bob","IT",45000),
            new Employee(104,"David","Finance",90000)
        );

        Map<String,Double> result = employees.stream()
                 .collect(Collectors.groupingBy(n-> n.getDepartment(),Collectors.averagingDouble(n-> n.getSalary())));

        // Option 1
        // result.entrySet()
        //       .stream()
        //       .max(Comparator.comparing(n->n.getValue()))
        //       .map(n->n.getKey())
        //       .ifPresent(System.out::println);
        
        //Option 2

        Map.Entry<String,Double> output = result.entrySet()
                                                .stream()
                                                .max(Map.Entry.comparingByValue())
                                                .orElseThrow();
        System.out.println(output);
        
    }
}
