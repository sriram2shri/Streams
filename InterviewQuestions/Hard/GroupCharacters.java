package InterviewQuestions.Hard;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupCharacters {
    public static void main(String[] args){
        List<Character> chars = Arrays.asList('A','b','3','Z','x','#','7','m','@');
        Map<String,List<Character>> result = chars.stream()
                             .collect(Collectors.groupingBy(e->{
                                if(Character.isLowerCase(e)){
                                    return "Lowercase";
                                }
                                else if(Character.isUpperCase(e)){
                                    return "Uppercase";
                                }
                                else if(Character.isDigit(e)){
                                    return "Digit";
                                }
                                else{
                                    return "Other";
                                }
                             }));
        System.out.println(result);
    }
}
