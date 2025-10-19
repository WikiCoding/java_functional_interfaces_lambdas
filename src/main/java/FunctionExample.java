import java.util.function.Function;

public class FunctionExample {
    public static void main(String[] args) {
        /** Accepts one argument and returns a result **/
        Function<String, Integer> findLength = (str) -> str.length();

        String str = "Tiago";
        int strLength = findLength.apply(str);

        System.out.println("Length of " + str + " is " + strLength);
    }
}
