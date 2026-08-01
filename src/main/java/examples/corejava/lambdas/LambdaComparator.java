package examples.corejava.lambdas;

import java.util.Comparator;

public class LambdaComparator {

    /**
     * Compare two strings using different ways of defining a Comparator interface. Output:
     * <p>
     * Comparing with anonymous implementation:
     * -23
     * Comparing with lambda expression:
     * -23
     * Comparing with simplified lambda expression:
     * -23
     * Comparing with method reference:
     * -23
     */
    public static void main(String[] args) {

        String a = "Adam";
        String b = "Xavier";

        System.out.println("Comparing with anonymous implementation: ");
        System.out.println(compareWithAnonymousImplementation(a, b));

        System.out.println("Comparing with lambda expression:");
        System.out.println(compareWithLambda(a, b));

        System.out.println("Comparing with simplified lambda expression:");
        System.out.println(compareWithSimplifiedLambda(a, b));

        System.out.println("Comparing with method reference:");
        System.out.println(compareWithMethodReference(a, b));

    }

    /* Anonymous class: the most verbose option. Useful for teaching the mechanics, but usually avoided in modern Java
    when a lambda is enough. */
    private static int compareWithAnonymousImplementation(String a, String b) {
        Comparator<String> stringComparator = new Comparator<String>() {
            @Override
            public int compare(String o1, String o2) {
                return o1.compareTo(o2);
            }
        };
        return stringComparator.compare(a, b);
    }

    // Lambda expression: shorter and clearer than an anonymous class for simple functional logic.
    private static int compareWithLambda(String a, String b) {
        Comparator<String> stringComparator = (String o1, String o2) -> o1.compareTo(o2);
        return stringComparator.compare(a, b);
    }

    // Simplified lambda: the same behavior as the previous one, just with type inference and less noise.
    private static int compareWithSimplifiedLambda(String a, String b) {
        Comparator<String> stringComparator = (o1, o2) -> o1.compareTo(o2);
        return stringComparator.compare(a, b);
    }

    /* Method reference: the most concise version here. It is equivalent to a lambda that only forwards
    to an existing method, so it improves readability when no extra logic is needed. */
    private static int compareWithMethodReference(String a, String b) {
        Comparator<String> stringComparator = String::compareTo;
        return stringComparator.compare(a, b);
    }

}
