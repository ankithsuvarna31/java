import java.util.HashMap;
import java.util.Map;

public class slowApi {

    public static void main(String[]args){
          HashMap<String, Integer> responseTimes = new HashMap<>();

        responseTimes.put("Login", 250);
        responseTimes.put("Deposit", 720);
        responseTimes.put("Withdrawal", 500);
        responseTimes.put("Balance", 150);

        int maxTime = 0;
        String slowestApi = "";

        for (Map.Entry<String, Integer> entry : responseTimes.entrySet()) {

            String apiName = entry.getKey();
            int responseTime = entry.getValue();

            if (responseTime > maxTime) {
                maxTime = responseTime;
                slowestApi = apiName;
            }
        }

        System.out.println("Slowest API: " + slowestApi);
        System.out.println("Response time: " + maxTime + " ms");
    }
}


    
