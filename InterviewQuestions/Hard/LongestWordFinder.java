package InterviewQuestions.Hard;

import java.util.Arrays;
import java.util.Comparator;

public class LongestWordFinder {
    public static void main(String[] args){
        String sentence = "Hi Sriram,you are selected   for the interview.";

        String word = Arrays.stream(sentence.replaceAll("[^a-zA-Z0-9]"," ")
                                            .split("\\s+"))
              .peek(System.out::println)
              .max(Comparator.comparing(n->n.length()))
              .orElse(null);
        System.out.println(word);
    }   
}
