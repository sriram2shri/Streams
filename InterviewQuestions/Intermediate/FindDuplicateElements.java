package InterviewQuestions.Intermediate;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FindDuplicateElements {
    public static void main(String[] args){
        List<Integer> numbers = Arrays.asList(1,2,3,4,5,4,5,6,7,2);
        Map<Integer,Long> result =numbers.stream()
               .collect(Collectors.groupingBy(n->n,Collectors.counting()));
               
        System.out.println(result);
         
        List<Integer> duplicates =  result.entrySet()
                     .stream()
                     .filter(n->n.getValue()>1)
                     .map(n->n.getKey())
                     .toList();

        System.out.println(duplicates);
    }
}
