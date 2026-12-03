import java.util.HashSet;

public class rm {

    public static void main(String[]args){

        HashSet<Integer> setA = new HashSet<>();

setA.add(100);
setA.add(200);
setA.add(300);

HashSet<Integer> setB = new HashSet<>();

setB.add(200);
setB.add(400);

HashSet<Integer> setC = new HashSet<>(setA);

System.out.println(setC.removeAll(setB));
System.out.println(setA);
System.out.println(setB);
System.out.println(setC);
System.out.println(setC.size());
    }
}

// Practice question 3 — Copying and removing elements