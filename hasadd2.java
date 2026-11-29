import java.util.HashSet;

public class hasadd2 {

    public static void main(String[] args) {
        
        HashSet<String> setA = new HashSet<>();

setA.add("Login");
setA.add("Deposit");
setA.add("Withdrawal");

HashSet<String> setB = new HashSet<>();

setB.add("Login");
setB.add("Balance");
setB.add("Order");

System.out.println(setA.addAll(setB));
System.out.println(setA.size());
System.out.println(setB.size());
System.out.println(setA.contains("Order"));
    }
}