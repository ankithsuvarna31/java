/*Question: Write a Java program that prints only the APIs whose status code is 200. */

import java.util.HashMap;
import java.util.Map;

public class revApi {

    public static void main(String[] args) {

        HashMap<String,Integer>apiStatus=new HashMap<String,Integer>();
        apiStatus.put("Login", 200);
apiStatus.put("Deposit", 500);
apiStatus.put("Withdrawal", 400);
apiStatus.put("Balance", 200);
                for (Map.Entry<String, Integer> entry : apiStatus.entrySet()) {

String apiName = entry.getKey();
int statuscode = entry.getvalue();

if (statuscode == 200);
 System.out.println(apiName + " passed with status " + statuscode);




    }
}
}