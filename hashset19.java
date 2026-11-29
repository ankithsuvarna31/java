import java.util.HashSet;

public class hashset19 {

    public static void main(String[] args) {

        HashSet<Integer> orders = new HashSet<>();

        Integer[] ids = {101, 102, 101, 103, 104, 102, 105};

        int count = 0;

        for (Integer id : ids) {

            if (orders.add(id) == false) {
                System.out.println("Duplicate: " + id);
                count++;
            }
        }

        System.out.println("Total duplicates: " + count);
        System.out.println("Total unique orders: " + orders.size());
    }
}