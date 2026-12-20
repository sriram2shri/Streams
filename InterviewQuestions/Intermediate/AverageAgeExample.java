package InterviewQuestions.Intermediate;

import java.util.Arrays;
import java.util.List;

import InterviewQuestions.dto.Person;

public class AverageAgeExample {
    public static void main(String[] args){
        List<Person> people = Arrays.asList(
            new Person("Alice",25),
            new Person("Bob",30),
            new Person("Charlie",28),
            new Person("David",35)
        );

        // Option 1
        double avg_age = people.stream()
                      .mapToInt(Person::getAge)
                      .peek(System.out::println)
                      .average()
                      .orElse(0.0);

        // Option 2
        double average = people.stream()
              .map(Person::getAge)
              .mapToInt(Integer::intValue)
              .average()
              .orElse(0.0);
        System.out.println(average);

        System.out.println(avg_age);

    }
}
