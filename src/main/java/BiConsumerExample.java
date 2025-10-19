import java.util.function.BiConsumer;

public class BiConsumerExample {
    public static void main(String[] args) {
        BiConsumer<String, String> concatAndPrint = (str1, str2) -> concatAndPrint(str1, str2);

        concatAndPrint.accept("Tiago", "Castro");
    }

    private static void concatAndPrint(String str1, String str2) {
        String result = str1 + " " + str2;
        System.out.println(result);
    }
}
