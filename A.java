import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class A {
    public static void main(String[] args) {
   List<Integer> numbers = Arrays.asList(11, 23, 34, 45, 56, 67, 34, 23, 34, 45);

   numbers.stream().collect(Collectors.groupingBy(n -> n,Collectors.counting()0))
           .entrySet()
           .stream()
           .filter(entry -> entry.getValue()>1)
           .map(Map.Entry::getKey)
        System.out.println();
    }
}

