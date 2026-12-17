package InterviewQuestions.SuperEasy;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class SuperEasy {
    public static void main(String[]args){
        List<Integer> numbers = Arrays.asList(1,2,3,4,5,6,6,9,7,8,11,10,12,13);
        List<Integer> result = numbers.stream()
                             //.filter(n->n%2 == 0)
                             //.forEach(System.out::println);
                             // .peek(System.out::println)
                             //.map(n->n*n)
                             .collect(Collectors.toList());
        System.out.println(result);

        long num = numbers.stream()
                         //.filter(n->n>5)
                         //.findFirst()
                         //.orElse(0);
                         //.count();
                         //.reduce(Integer::sum)
                         //.mapToLong(Integer::longValue)
                         //.reduce(1,(a,b)-> a*b);
                         //.filter(n->n%2 ==0)
                         //.reduce(Integer::sum)
                         //.orElse(0);
                         .max(Comparator.naturalOrder())
                         .orElse(0);
        System.out.println(num);
    }
}
