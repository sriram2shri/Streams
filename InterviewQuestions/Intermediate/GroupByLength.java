package InterviewQuestions.Intermediate;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupByLength {
    public static void main(String[]args){
    List<String> names = Arrays.asList("apple","bat","apple","bat","goat");
    Map<Integer,List<String>> result = names.stream()
                                            .collect(Collectors.groupingBy(String::length)); // n->n.length()
    System.out.println(result);

    //count occurence
    // Map<String,Long> result = names.stream()
    // .collect(Collectors.groupingBy(n->n,Collectors.counting()));

    System.out.println(result);
                     
    }
}
