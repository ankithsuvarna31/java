import java.util.HashSet;

public class haset6 {

    public static void main(String[] args) {
        HashSet<Integer> orderIds = new HashSet<>();

orderIds.add(101);
orderIds.add(102);
orderIds.add(103);

System.out.println(orderIds.remove(102));
System.out.println(orderIds.remove(104));
System.out.println(orderIds.contains(102));
System.out.println(orderIds.contains(103));
System.out.println(orderIds.size());
    }
}