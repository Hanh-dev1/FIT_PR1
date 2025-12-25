package Tutorial_08;
import java.util.*;

public class EngVieDictionary {
    public static void main (String [] args) {
        Map<String, String> dictionary = new HashMap<> ();
        dictionary.put("novel", "tieu thuyet");
        dictionary.put("bag", "cap sach");
        dictionary.put("pen", "but");

        Scanner sc = new Scanner (System.in);
        while(true) {
            System.out.println("Enter a word: ");
            String word = sc.nextLine();
            if(dictionary.containsKey(word)) {
                System.out.println(dictionary.get(word));
            } else {
                System.out.println("Meaning not found");
            }

            System.out.println("Continue? 1.Yes 2.No");
            int choice = sc.nextInt();
            if(choice != 1) {
                break;
            }
        }
    }
}
