import java.util.HashSet;

public class addHaset1 {

    public static void main(String[] args) {
         HashSet<Integer> statusCodes = new HashSet<>();

        statusCodes.add(200);
        statusCodes.add(500);
        statusCodes.add(200);
        statusCodes.add(400);
        statusCodes.add(500);

        System.out.println(statusCodes.size());
        System.out.println(statusCodes.contains(200));
        System.out.println(statusCodes.contains(404));
    }
}
    