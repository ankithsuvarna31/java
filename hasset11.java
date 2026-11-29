import java.util.HashSet;

public class hasset11 {

    public static void main(String[] args) {
        
        HashSet<Integer> statusCodes = new HashSet<>();

System.out.println(statusCodes.isEmpty());

statusCodes.add(200);
statusCodes.add(500);
statusCodes.add(200);

System.out.println(statusCodes.size());
System.out.println(statusCodes.isEmpty());

statusCodes.clear();

System.out.println(statusCodes.contains(200));
System.out.println(statusCodes.size());
System.out.println(statusCodes.isEmpty());

statusCodes.add(404);

System.out.println(statusCodes.size());
    }
}