import java.util.HashSet;

public class remall5 {

    public static void main(String[] args) {
        
        HashSet<Integer> setA = new HashSet<>();
HashSet<Integer> setB = new HashSet<>();

setA.add(100);
setA.add(200);
setA.add(300);


setB.add(200);
setB.add(400);

System.out.println(setA.retainAll(setB));
System.out.println(setA);

System.out.println(setA.addAll(setB));
System.out.println(setA);

System.out.println(setA.removeAll(setB));
System.out.println(setA.isEmpty());
    }
}