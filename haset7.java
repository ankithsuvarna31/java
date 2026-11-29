import java.util.HashSet;

public class haset7 {

    public static void main(String[] args) {
        HashSet<String> apis = new HashSet<>();

apis.add("Login");
apis.add("Deposit");

System.out.println(apis.size());
System.out.println(apis.isEmpty());

apis.clear();

System.out.println(apis.size());
System.out.println(apis.isEmpty());
    }
}