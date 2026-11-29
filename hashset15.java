



import java.util.HashSet;
public class hashset15{

    public static void main (String[]args){
      HashSet<Integer>statusCode=new HashSet<>();
        statusCode.add(200);
        statusCode.add(500);
        statusCode.add(401);
        statusCode.add(200);
        statusCode.add(404);
        statusCode.add(500);
        statusCode.add(201);
        statusCode.add(403);
        int count =0;

        for (Integer code:statusCode){
               if (code >= 200 && code <= 299)
                count++;
        }

              System.out.println(count);
}
}