package InterviewQuestions.Hard;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class BiagramFrequency {
    public static void main(String[] args){
        String paragraph = "Sriram,you are selected for the next round for the process.";
        List<String> result = Arrays.stream(paragraph.replaceAll("[^a-zA-Z0-9]"," ")
                               .split(" "))
                               .toList();
        System.out.println(result);
        
        List<String> output = IntStream.range(0,result.size()-1)
        .mapToObj(i->result.get(i)+" "+result.get(i+1))
        .toList();
        
        System.out.println(output);

        Map<String,Long> count = output.stream()
              .collect(Collectors.groupingBy(n->n,Collectors.counting()));

        System.out.println(count);

        //Option 2
        // String[] result = paragraph.replaceAll("[^a-zA-Z0-9]"," ")
        //                        .split(" ");
        
        // List<String> output = IntStream.range(0,result.length-1)
        // .mapToObj(i->result[i]+" "+result[i+1])
        // .toList();
        
        // System.out.println(output);

        // Map<String,Long> count = output.stream()
        //       .collect(Collectors.groupingBy(n->n,Collectors.counting()));

        // System.out.println(count);

    }
}
