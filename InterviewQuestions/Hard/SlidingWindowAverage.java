package InterviewQuestions.Hard;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

public class SlidingWindowAverage {
    public static void main(String[]args){
        List<Integer> numbers = Arrays.asList(4,8,15,16,23,42);
        //Output: [9.0, 13.0, 18.0, 27.0]

        int window_size = 3;

    //Option 1
        List<Double> result = IntStream.range(0,numbers.size()- window_size + 1)
        .mapToObj(i -> numbers.subList(i,i+window_size)
        .stream()
        .mapToInt(Integer::intValue)
        .average()
        .orElse(0.0))
        .toList();
    System.out.println(result);

    //Option 2

    List<Double> output = IntStream.range(0,numbers.size()- (window_size-1))
    .mapToObj(i->numbers.subList(i,window_size+i))
    .peek(System.out::println)
    .map(n->n.stream()
             .mapToInt(Integer::intValue)
             .average()
             .orElse(0.0))
    .toList();
    System.out.println(output);
    }
}
