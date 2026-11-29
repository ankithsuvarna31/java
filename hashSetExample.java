import java.util.HashSet;

public class hashSetExample{
    public static void main (String[]args){

             HashSet<String> apiNames = new HashSet<>();

        apiNames.add("Login");
        apiNames.add("Deposit");
        apiNames.add("Withdrawal");
        apiNames.add("Login");
        apiNames.add("Deposit");

        System.out.println(apiNames);
        System.out.println(apiNames.size());
    }
}
    