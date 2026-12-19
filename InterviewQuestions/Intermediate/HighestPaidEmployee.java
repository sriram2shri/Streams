package InterviewQuestions.Intermediate;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import InterviewQuestions.Intermediate.dto.Employee;

public class HighestPaidEmployee {
    public static void main(String[]args){
        List<Employee> employees = Arrays.asList(
            new Employee(101,"John","HR",50000),
            new Employee(102,"Alice","IT",70000),
            new Employee(103,"Bob","IT",45000),
            new Employee(104,"David","Finance",90000)
        );

        Map<String,Optional<Employee>> result = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,Collectors.maxBy(Comparator.comparing(Employee::getSalary))));

        System.out.println(result);
    }
}