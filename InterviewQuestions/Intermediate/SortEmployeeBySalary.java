package InterviewQuestions.Intermediate;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import InterviewQuestions.Intermediate.dto.Employee;

public class SortEmployeeBySalary {
    public static void main(String[]args){
        List<Employee> employees = Arrays.asList(
            new Employee(101,"John","HR",50000),
            new Employee(102,"Alice","IT",70000),
            new Employee(103,"Bob","IT",45000),
            new Employee(104,"David","Finance",90000)
        );

        List<Employee> asc_Salary = employees.stream()
                                    .sorted(Comparator.comparing(Employee::getSalary))
                                    .filter(n->n.getSalary()>50000) // just to see the greater than salary
                                    .collect(Collectors.toList());
        System.out.println(asc_Salary);

        List<Employee> des_Salary = employees.stream()
                                    .sorted(Comparator.comparing(Employee::getSalary).reversed())
                                    .toList();
        System.out.println(des_Salary);
    }
}
