package InterviewQuestions.Intermediate;

import java.util.Comparator;
import java.util.Map;
import java.util.stream.Collectors;

public class MostFrequentCharacter {
    public static void main(String[] args){
        String input = "banana";

        Map<Character,Long> result =input.chars()
                                         .mapToObj(c->(char)c)
                                         .collect(Collectors.groupingBy(c->c,Collectors.counting()));
                                         
                                         result.entrySet()
                                         .stream()
                                         .max(Comparator.comparing(n->n.getValue()))
                                         .map(n->n.getKey())
                                         .ifPresent(System.out::println);

        System.out.println(result);
    }
}
