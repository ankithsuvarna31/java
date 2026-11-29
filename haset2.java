import java.util.HashSet;

public class haset2 {

    public static void main(String[] args) {
        
        HashSet<Integer> orderIds = new HashSet<>();

System.out.println(orderIds.add(101));
System.out.println(orderIds.add(102));
System.out.println(orderIds.add(101));
System.out.println(orderIds.add(103));
System.out.println(orderIds.size());
    }
}