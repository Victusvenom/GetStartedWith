import java.util.Arrays;
import java.util.stream.Collectors;

public class CapitalWord {

    public static void main(String[] args){
         String input ="this is some random sentence for testing";

         String result = Arrays.stream(input.split("\\s+")).map(word -> word.substring(0,1)
                 .toUpperCase() + word.substring(1)).collect(Collectors.joining(" "));

         System.out.println(result);

    }
}
