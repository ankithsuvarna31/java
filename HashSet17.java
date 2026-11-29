




import java.util.HashSet;
public class HashSet17 {

    public static void main(String[] args) {

        HashSet<Integer> statusCode = new HashSet<>();

        statusCode.add(200);
        statusCode.add(500);
        statusCode.add(401);
        statusCode.add(200);
        statusCode.add(404);
        statusCode.add(500);
        statusCode.add(201);
        statusCode.add(403);

        int successfulCount = 0;
        int failureCount = 0;

        for (Integer code : statusCode) {

            if (code >= 200 && code <= 299) {
                successfulCount++;
            } 
            else if (code >= 400 && code <= 599) {
                failureCount++;
            }

        } // For-each loop ends here

        System.out.println("Successful: " + successfulCount);
        System.out.println("Failure: " + failureCount);

    }
}

