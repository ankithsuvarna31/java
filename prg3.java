import java.util.HashSet;
import java.util.Set;

public class prg3 {
    public static void main(String[] args) {
        // Initialize expected orders (setA)
        HashSet<String> expectedOrders = new HashSet<>();
        expectedOrders.add("ORD101");
        expectedOrders.add("ORD102");
        expectedOrders.add("ORD103");

        // Initialize actual orders returned by the API (setB)
        HashSet<String> actualOrders = new HashSet<>();
        actualOrders.add("ORD101");
        actualOrders.add("ORD102");
        actualOrders.add("ORD103");
        actualOrders.add("ORD104");
        actualOrders.add("ORD105");

       
       HashSet<String> unexpectedOrders = new HashSet<>(actualOrders);

  
        unexpectedOrders.removeAll(expectedOrders);

        // Print the results
        System.out.println("Unexpected Orders: " + unexpectedOrders);
        System.out.println("Total Unexpected Orders: " + unexpectedOrders.size());
    }
}
