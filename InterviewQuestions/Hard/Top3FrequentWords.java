package InterviewQuestions.Hard;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Top3FrequentWords {
    public static void main(String[] args){
        String paragraph = "Sriram   you are selected,Sriram you are moving to the next process,Good progress Sriram";

        List<String> result = Arrays.stream(paragraph.replaceAll("[^a-zA-Z0-9\\s]"," ")
                               .split("\\s+"))
              .collect(Collectors.groupingBy(n->n,Collectors.counting()))
              .entrySet()
              .stream()
              .sorted(Comparator.comparingLong(Map.Entry<String,Long>::getValue).reversed())
              .limit(3)
              .map(Map.Entry::getKey)
              .collect(Collectors.toList() );
              

        System.out.println(result);
    }
}
