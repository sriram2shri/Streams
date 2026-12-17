package InterviewQuestions.SuperEasy;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class CreateStreams {
    public static void main(String[] args) {
        
        //1.Array -> Stream
        String[] arr = {"Sriram","Sri Ranjini","Arul","Bharath"};
        Stream<String> stream1 = Arrays.stream(arr);
        
        //2.List -> Stream
        List<String> names = Arrays.asList("Sriram","Sri Ranjini","Arul","Bharath");
        Stream<String> name = names.stream();

        //3.Stream of (creating the values)
        Stream<Integer> num = Stream.of(1,2,3);

        //4.Stream generate - Supplier(takes nothing,returns the output)
        Stream<Double> num1 = Stream.generate(Math::random).limit(5);
    }
}
