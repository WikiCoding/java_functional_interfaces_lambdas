import java.util.function.Predicate;

public class PredicateExample {
    public static void main(String[] args) {
        /** Lazy evaluation for comparisons returning booleans **/

        Predicate<String> predicate = (str) -> str.length() > 5;
        System.out.println("Testing string length > 5 for \"Tiago \": " + predicate.test("Tiago "));
        System.out.println("Testing string length > 5 for \"T\": " + predicate.test("T"));

        /** There are other methods to make comparisons like .and(), .or(), .not(), .negate(), .isEqual() **/
    }
}
