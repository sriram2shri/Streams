package InterviewQuestions.Hard;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import InterviewQuestions.dto.Employee;

public class SalaryRangeGrouing {
    public static void main(String[] args){
    List<Employee> employees = Arrays.asList(
            new Employee(101,"John","HR",50000),
            new Employee(102,"Alice","IT",70000),
            new Employee(103,"Bob","IT",45000),
            new Employee(104,"David","Finance",90000)
        );

        Map<String,List<Employee>> result = employees.stream()
                 .collect(Collectors.groupingBy(e->{
                    if(e.getSalary()<=50000){
                        return "LOW";
                    }
                    if(e.getSalary()<90000){
                        return "MEDIUM";
                    }
                    else{
                        return "HIGH";
                    }
                 }));

        System.out.println(result);

        result.forEach((name,employee)->
             System.out.println(name +" -> "+ employee));

        }
    }

