import java.util.HashSet;

public class remall2 {

    public static void main(String[] args) {
        HashSet<Integer> setA = new HashSet<>();
HashSet<Integer> setB = new HashSet<>();

setA.add(10);
setA.add(20);
setA.add(30);

setB.add(40);
setB.add(50);

System.out.println(setA.removeAll(setB));
System.out.println(setA);
System.out.println(setB);
System.out.println(setA.size());
System.out.println(setA.contains(20));
    }
}