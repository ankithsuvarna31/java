import java.util.HashSet;

public class hasadd1 {

        public static void main(String[] args){

            HashSet<Integer> setA = new HashSet<>();

        setA.add(200);
        setA.add(400);
        setA.add(500);

        HashSet<Integer> setB = new HashSet<>();

        setB.add(400);
        setB.add(500);
        setB.add(404);

        setA.addAll(setB);

        System.out.println(setA);
        System.out.println(setA.size());
    }
}
        
