package InterviewQuestions.Easy;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Easy {
    public static void main(String[]args){
        List<Integer> numbers = Arrays.asList(5,2,8,2,3,5,9,3,-1,-2);
        // duplicates elemnent            
        Set<Integer> num  = numbers.stream() // Set<Integer> num = new HashSet<>(numbers)
                            //  .distinct()
                            //  .forEach(System.out::println);
                            .collect(Collectors.toSet());
        System.out.println(num);

        // Find the average - inga Stream<Integer> la average method in-built ah illa so IntStream ku maathi athula irunthu average ah call pannalam,.mapToInt(Integer::intValue)
        double avg_value = numbers.stream()
               .mapToInt(Integer::intValue)
               .average()
               .orElse(0.0);
        System.out.println(avg_value);

        // sort the list in ascen & desen 
        List<Integer> num1 = numbers.stream()
                                    .sorted() // - Ascending
                                    .peek(System.out::println)
                                    .sorted(Comparator.reverseOrder()) // - Desending
                                    .collect(Collectors.toList());
        System.out.println(num1);

        // count the name starts with A
        List<String> names = Arrays.asList("Aravind","Akshay","Bheem","Kesavan");

        long count = names.stream()
                                .filter(n->n.startsWith("A"))
                                .count();
        System.out.println(count);

        // To join all the Strings in a List into a single comma-separated String

        String name1 = names.stream()
                            .collect(Collectors.joining(","));
        System.out.println(name1);

        // Check if all elements are positive
        boolean match =numbers.stream()
               .allMatch(n->n>0);
        System.out.println(match);

        //Check if any number is divisible by 3   anyMatch,allMatch - returns boolean type
        boolean match1= numbers.stream()
               .anyMatch(n->n%3==0);
        System.out.println(match1);

        //flatten the list of List
        List<List<Integer>> arrNum = Arrays.asList(
              Arrays.asList(1,2,3),
              Arrays.asList(4,5,6),
              Arrays.asList(7,8,9)
        );

        List<Integer> num3 = arrNum.stream()
                                   .flatMap(Collection::stream)//(List::stream)
                                   .collect(Collectors.toList());
        System.out.println(num3);

        // Find the first non-empty String in a list
        List<String> str1 = Arrays.asList("","","Ram","Pavan","","Kiran");
           String name4 =  str1.stream()
            .filter(n-> !n.isEmpty())
            .findFirst()
            .orElse("There is no non-empty elements are present");

        System.out.println(name4);

        //Find the second highest element in the list

        int num5 = numbers.stream()
                          .sorted(Comparator.reverseOrder())
                          .skip(1)
                          .findFirst()
                          .orElse(0);
        System.out.println(num5);
    }
}
