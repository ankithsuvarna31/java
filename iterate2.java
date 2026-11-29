
import java.util.HashSet;
import java.util.Iterator;
public class iterate2 {

    public static void main (String[]args){


        HashSet<Integer> statusCode = new HashSet<>();

        statusCode.add(200);
        statusCode.add(500);
        statusCode.add(201);
        statusCode.add(404);

        Iterator<Integer> itr = statusCode.iterator();

        while (itr.hasNext()) {

            Integer code = itr.next();

            if (code >= 400) {
                itr.remove();
            }
        }

        System.out.println(statusCode);
        System.out.println(statusCode.size());
    }
}
    