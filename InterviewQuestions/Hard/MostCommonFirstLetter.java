package InterviewQuestions.Hard;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import InterviewQuestions.dto.Employee;

public class MostCommonFirstLetter {
    public static void main(String [] args){
    List<Employee> employees = Arrays.asList(
            new Employee(101,"John","HR",50000),
            new Employee(102,"Alice","IT",70000),
            new Employee(103,"Bob","IT",45000),
            new Employee(104,"Arul","Finance",90000)
        );
    
    Map<Character,Long> result =employees.stream()
             .map(n->n.getName().charAt(0))
             .collect(Collectors.groupingBy(n->n,Collectors.counting()));

    Character output = result.entrySet()
           .stream()
           .max(Comparator.comparing(n->n.getValue()))
           .map(n->n.getKey())
           .orElse(null);

    System.out.println(output);
    }        
}
