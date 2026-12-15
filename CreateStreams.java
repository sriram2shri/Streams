import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class CreateStreams {
    public static void main(String[] args){

        List<Integer> numbers = Arrays.asList(10,30,20,20,50,42);
    //     // // 1.List -> Stream
    //     // Stream<Integer>stream1 = numbers.stream();

    //     // Integer [] arr = {10,20,30};
    //     // //2. Array -> Stream
    //     // Stream<Integer> stream2 = Arrays.stream(arr);

    //filtering - acts as a gate(Predicate - if condition is true it will execute)
        numbers.stream()        
               .filter(n-> n>20)
               .forEach(System.out::println);

    //mapping - transforming
        List<String> names = Arrays.asList("sriram","vishwa","aneesha","sri");
        names.stream()
               .map(String::toUpperCase) //(n->n.toUpperCase())
               .forEach(System.out::println);
    
    //reduce - it means reduce the all elements into one & it is a Terminal Operation 
        int num = numbers.stream()
               .reduce(Integer::sum) // (0,(a,b)->a+b); sum na addition aagum athae edathula min,max pota values kudukum
               .orElse(0);
               System.out.println(num);
    
    // flatmap - transform each element into a stream and flattens all those streams into a single stream
        List<List<String>> name = Arrays.asList(
                           Arrays.asList("Sriram", "Vishwa"),
                           Arrays.asList("Aneesha", "Ranjini"),
                           Arrays.asList("Aneesha", "Arun")
                        );
                
        name.stream()
             .flatMap(n->n.stream()) // (Collection::stream)
             .forEach(System.out::println);
      
    //peek - prints the element of our stream
        name.stream()
            //.peek(System.out::println)
            .flatMap(Collection::stream)
            .peek(System.out::println)
            .collect(Collectors.toList());

    //         // inga na collect method use pannalum System.out.println podala ana peek naaala easy ah enga result pakanumo anga pathukalm without saving the result

    // //distinct - clear duplicates 
        name.stream()
            .flatMap(Collection::stream)
            .distinct()
            .forEach(System.out::println);

    // sorted - sort the elements,skip - skip n elements,limit - only limits that amount of elements
        name.stream()
            .flatMap(n-> n.stream())
            .sorted(Comparator.comparingInt(String::length)) // length vachu sort pandrom then reversed order ithulaaye na .reversed()  and Comparator.reversedOrder() is for normal reverse elements
            .distinct()
            .limit(4)
            .skip(3)
            .forEach(System.out::println);

    // groupingBy & partitioningBy used for creating the groups based on the condition 
    //groupingBy - la condition etha maari group panikalam
    //partitionBy la boolean pattern onnu true ilana false

    // min & max
        int result = numbers.stream()
               .min(Comparator.naturalOrder()) // .min(Integer::compareTo)
               .orElse(0);
               //.forEach(System.out::print);
        System.out.println(result);

    // count - for counting the values
        long count_num = numbers.stream()
                                .count();
        System.out.println(count_num);

    // findFirst() and anyMatch(boolean return type) also belongs to terminal operation 
    }
}
