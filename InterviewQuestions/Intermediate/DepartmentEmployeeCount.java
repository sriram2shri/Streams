package InterviewQuestions.Intermediate;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.stream.Collectors;

import InterviewQuestions.Intermediate.dto.Employee;

public class DepartmentEmployeeCount {
    public static void main(String[]args){
        List<Employee> employees = Arrays.asList(
            new Employee(101,"John","HR",50000),
            new Employee(102,"Alice","IT",70000),
            new Employee(103,"Bob","IT",45000),
            new Employee(104,"David","Finance",90000)
        );

        Map<String,Long> result = employees.stream()
                 .collect(Collectors.groupingBy(Employee::getDepartment,Collectors.counting()));

    // Option 1:             
    //     result.forEach((department,count)-> {
    //       if(count>1){
    //       System.out.println(department +" = "+ count);
    //       }
    // });
        
    // Option 2:
        // List<Map.Entry<String,Long>> count = result.entrySet() // entrySet->conversion of Map to Key & value pair then stream can access it
        //                                        .stream()
        //                                        .filter(n-> n.getValue()>1)
        //                                        .toList();
        
        // System.out.println(count);
        // System.out.println(result);

    // Option 3:
        for (Map.Entry<String, Long> entry : result.entrySet()) {

           System.out.println(entry.getKey());
           System.out.println(entry.getValue());
        }
    }
}
