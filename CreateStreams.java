import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class CreateStreams {
    public static void main(String[] args){

        List<String> names = Arrays.asList("Sriram","Sri_Ranjini","Aneesha");
        // 1.List -> Stream
        Stream<String> stream1 = names.stream();

        String [] arr = {"Sri","Ranj"};
        //2. Array -> Stream
        Stream<String> stream2 = Arrays.stream(arr);

        //filtering
        names.stream()        
             .filter(n->n.startsWith("A"))
             .forEach(System.out::print);

    }
}
