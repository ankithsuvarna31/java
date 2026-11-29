import java.util.HashSet;

public class hasset13 {

    public static void main(String[] args) {
        
        HashSet<Integer>statusCode= new HashSet<>();
        statusCode.add(200);
        statusCode.add(500);
        statusCode.add(400);
        statusCode.add(200);
        statusCode.add(200);
        statusCode.add(404);
        statusCode.add(500);
        for (Integer code:statusCode){
            System.out.println(code);
        }
        System.out.println(""+statusCode.size());

    }
}