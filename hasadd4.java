import java.util.HashSet;

public class hasadd4 {

    public static void main(String[] args) {
        
        HashSet<Integer> setA = new HashSet<>();

setA.add(10);
setA.add(20);
setA.add(30);

HashSet<Integer> setB = new HashSet<>();

setB.add(10);
setB.add(20);
setB.add(40);

System.out.println(setA.retainAll(setB));
System.out.println(setA.retainAll(setB));
System.out.println(setA.size());
System.out.println(setB.size());
System.out.println(setA.contains(30));
    }
}