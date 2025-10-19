import java.util.function.BiFunction;

public class BiFunctionExample {
    public static void main(String[] args) {
        BiFunction<String, String, String> concat = (str1, str2) -> str1 + str2;

        String result = concat.apply("Tiago ", "Castro");
        System.out.println("Result: " + result);
    }
}
