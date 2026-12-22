package InterviewQuestions.Hard;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import InterviewQuestions.dto.Transaction;

public class HighestSpendDay {
    public static void main(String[] args){
        List<Transaction> transaction = Arrays.asList(
            new Transaction("T1",LocalDate.of(2026,12,10),300),
            new Transaction("T1",LocalDate.of(2026,12,10),300),
            new Transaction("T1",LocalDate.of(2026,12,11),300),
            new Transaction("T1",LocalDate.of(2026,12,11),400),
            new Transaction("T1",LocalDate.of(2026,12,12),500)
        );

        Map<LocalDate,Double> result = transaction.stream()
                   .collect(Collectors.groupingBy(n->n.getDate(),Collectors.summingDouble(n->n.getAmount())));

        Map.Entry<LocalDate,Double> output = result.entrySet()
              .stream()
              .max(Comparator.comparingDouble(n->n.getValue()))
              .orElse(null);

        System.out.println(result);
        System.out.println(output);
    }
}
