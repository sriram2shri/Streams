package InterviewQuestions.Intermediate;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class FirstNonRepeatingCharacter {
    public static void main(String[] args){
        String input = "swiss";

        Character result = input.chars()
             .mapToObj(c->(char)c)
             .collect(Collectors.groupingBy(c->c,LinkedHashMap::new,Collectors.counting()))
             .entrySet()
             .stream()
             .filter(n->n.getValue()==1)
             .findFirst()
             .map(Map.Entry::getKey)
             .orElse(null);

        System.out.println(result);
    }
}
