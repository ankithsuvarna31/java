import java.util.HashSet;

public class unexpectedorders {
    public static void main(String[] args) {

        HashSet<String> expected = new HashSet<>();

        expected.add("ORD101");
        expected.add("ORD102");
        expected.add("ORD103");
        expected.add("ORD104");

        HashSet<String> actual = new HashSet<>();

        actual.add("ORD101");
        actual.add("ORD103");
        actual.add("ORD105");
        actual.add("ORD106");

        // Find missing orders
        HashSet<String> missing = new HashSet<>(expected);
        missing.removeAll(actual);

        System.out.println("Missing Orders: " + missing);
        System.out.println("Total Missing: " + missing.size());

        // Find unexpected orders
        HashSet<String> unexpected = new HashSet<>(actual);
        unexpected.removeAll(expected);

        System.out.println("Unexpected Orders: " + unexpected);
        System.out.println("Total Unexpected: " + unexpected.size());

        // Find common orders
        HashSet<String> common = new HashSet<>(expected);
        common.retainAll(actual);

        System.out.println("Common Orders: " + common);
        System.out.println("Total Common: " + common.size());
    }
}