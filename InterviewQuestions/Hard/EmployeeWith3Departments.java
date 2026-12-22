package InterviewQuestions.Hard;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import InterviewQuestions.dto.Employee;

public class EmployeeWith3Departments{
    public static void main(String[] args){
        List<Employee> employees = Arrays.asList(
            new Employee(101,"John","HR",50000),
            new Employee(102,"John","IT",70000),
            new Employee(103,"Bob","IT",45000),
            new Employee(104,"John","Finance",90000),
            new Employee(105,"Bob","HR",50000),
            new Employee(106,"Ram","IT",70000),
            new Employee(107,"Dilip","IT",45000),
            new Employee(108,"Bob","Finance",90000)
        );

        Map<String,List<Employee>> result = employees.stream()
                 .collect(Collectors.groupingBy(n->n.getName()));

        List<String> output = result.entrySet()
                       .stream()
                       .filter(n->n.getValue().size()>=3)
                       .map(n->n.getKey())
                       .toList();
        System.out.println(output);
    }
}