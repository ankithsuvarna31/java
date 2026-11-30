import java.util.HashSet;

public class remall3 {

    public static void main(String[] args) {
        
        HashSet<Integer> setA = new HashSet<>();
HashSet<Integer> setB = new HashSet<>();

setA.add(10);
setA.add(20);
setA.add(30);
setA.add(40);

setB.add(20);
setB.add(30);
setB.add(50);

System.out.println(setA.removeAll(setB));
System.out.println(setA);

System.out.println(setA.retainAll(setB));
System.out.println(setA.size());

System.out.println(setA.addAll(setB));
System.out.println(setA);

System.out.println(setA.removeAll(setB));
System.out.println(setA.isEmpty());
    }
}