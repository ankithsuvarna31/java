import java.util.HashSet;

public class ex1 {

    public static void main(String[]args)
    {

    HashSet<String>expected=new HashSet<>();
    expected.add("ORD101");
    expected.add("ORD102");
    expected.add("ORD103");
    expected.add("ORD104");
    HashSet<String>actual=new HashSet<>();
    actual.add("ORD101");
    actual.add("ORD103");
    actual.add("ORD105");
    actual.add("ORD106");
    HashSet<String>missing=new HashSet<>(expected);
    System.out.println(missing.removeAll(actual));
    System.out.println(missing);
    System.out.println(missing.size());


    }
}