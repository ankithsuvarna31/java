import java.util.HashSet;

public class HashSet18 {

    public static void main(String[] args) {

        HashSet<String> transactions = new HashSet<>();

        String[] ids = {
            "TXN101", "TXN102", "TXN101",
            "TXN103", "TXN102"
        };

        for (String id : ids) {

            if (!transactions.add(id)) {
                System.out.println("Duplicate: " + id);
            }
        }
    }
}