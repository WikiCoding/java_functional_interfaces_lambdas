import java.util.Random;
import java.util.function.Supplier;

public class SupplierExample {
    public static void main(String[] args) {
        /** Lazy run, takes in no args and runs and returns something when called get() **/
        Supplier<Integer> randomSupplier = () -> new Random().nextInt(100);

        int randomNumber = randomSupplier.get();
        System.out.println("Random Number: " + randomNumber);
    }
}
