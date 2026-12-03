import java.util.HashSet;
public class rm1{
    public static void main(String[]args){

        HashSet<Integer> setA = new HashSet<>();

setA.add(10);
setA.add(20);
setA.add(30);
setA.add(40);

HashSet<Integer> setB = new HashSet<>();

setB.add(20);
setB.add(40);
setB.add(50);

HashSet<Integer> setC = new HashSet<>(setA);

System.out.println(setC.retainAll(setB));
System.out.println(setA);
System.out.println(setB);
System.out.println(setC);
System.out.println(setC.size());
System.out.println(setC.contains(10));
    }
}