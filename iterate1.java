import java.util.HashSet;
import java.util.Iterator;

public class iterate1 {

    public static void main(String[] args) {

        HashSet<String> apis = new HashSet<>();

        apis.add("Login");
        apis.add("Deposit");
        apis.add("Withdrawal");

        Iterator<String> itr = apis.iterator();

        while (itr.hasNext()) {
            System.out.println(itr.next());
        }
    }
}