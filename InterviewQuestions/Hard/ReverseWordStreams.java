package InterviewQuestions.Hard;

import java.util.Arrays;
import java.util.stream.Collectors;

public class ReverseWordStreams {
    public static void main(String[] args){
        String paragraph = "Sriram you are selected";
       
        // output: uoy,marirS era detceles
        String result = Arrays.stream(paragraph.split(" "))
              .map(n-> new StringBuilder(n).reverse().toString())
              .collect(Collectors.joining(" "));

        System.out.println(result);
    }
}
