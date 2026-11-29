


import java.util.HashSet; 
public class hasset12{

    public static void main(String[]args){
        HashSet<String> apis = new HashSet<>();

        apis.add("Login");
        apis.add("Deposit");
        apis.add("Withdrawal");

        for (String api : apis) {
            System.out.println(api);
        }
    }
}
    