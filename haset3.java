import java.util.HashSet;

public class haset3 {

    public static void main(String[] args) {
        
        HashSet<String> apis = new HashSet<>();

System.out.println(apis.add("Login"));
System.out.println(apis.add("Deposit"));
System.out.println(apis.add("Deposit"));
System.out.println(apis.contains("Login"));
System.out.println(apis.contains("Withdrawal"));
System.out.println(apis.size());
    }
}