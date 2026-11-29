import java.util.HashSet;

public class hasadd3 {

        public static void main(String[] args)
        {

        HashSet<Integer> setA = new HashSet<>();

setA.add(200);
setA.add(400);
setA.add(500);

HashSet<Integer> setB = new HashSet<>();

setB.add(200);
setB.add(400);

System.out.println(setA.addAll(setB));
System.out.println(setA.size());

setB.add(404);

System.out.println(setA.addAll(setB));
System.out.println(setA.size());
System.out.println(setB.size());
        }
    }