import java.util.*;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class Test {

    public static void main(String[] args) {

        Predicate<String> isLongWord = str -> str.length() > 5;

        System.out.println(isLongWord.test("Hello"));      // Output: false
        System.out.println(isLongWord.test("Functional")); // Output: true

        Function<String, Integer> stringLength = str -> str.length();
        System.out.println(stringLength.apply("Hello"));  // Output: 5

        Consumer<String> printUpper = str -> System.out.println(str.toUpperCase());
        printUpper.accept("hello world");  // Output: HELLO WORLD

        List<String> names = Arrays.asList("Amit", "Rahul", "Sneha", "Ramesh", "Anjali");

        // Define predicates and functions for names
        Predicate<String> isLongName = name -> name.length() > 5;
        Function<String, String> toUpperCase = name -> name.toUpperCase();
        Consumer<String> printName1 = name -> System.out.println("Processed Name: " + name);

        // Process each name
        for (String name : names) {
            if (isLongName.test(name)) {
                String upperName = toUpperCase.apply(name);
                printName1.accept(upperName);
            } else {
                System.out.println("yo");
            }
        }
    }
}
