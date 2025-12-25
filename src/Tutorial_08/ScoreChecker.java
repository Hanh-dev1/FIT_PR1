package Tutorial_08;

import java.util.*;

public class ScoreChecker {
    public static void main (String[] args) {
        Map<String, Double> infor = new HashMap<> ();
        infor.put("Ann", 90.5);
        infor.put("Alice", 85.4);
        infor.put("Bob", 65.2);

        Scanner sc = new Scanner (System.in);
        System.out.println("Enter name: ");
        String name = sc.nextLine();

        if(infor.containsKey(name)) {
            System.out.println(infor.get(name));
        } else {
            System.out.println("Score not found");
        }
    }
}


