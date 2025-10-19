import java.util.function.Consumer;

public class ConsumerExample {
    public static void main(String[] args) {
        /** Accepts single input argument, runs something, returns nothing **/
        Consumer<String> consumer = (name) -> System.out.println("This is my name: " + name);

        consumer.accept("Tiago");
    }
}
