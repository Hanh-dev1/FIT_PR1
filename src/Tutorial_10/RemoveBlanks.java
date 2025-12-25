package Tutorial_10;

import java.io.*;
import java.util.*;

public class RemoveBlanks {
    public static void main (String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("input.txt"));
        PrintWriter w = new PrintWriter("output.txt");
        while(sc.hasNext()) {
            String s = sc.nextLine();
            if(!s.isEmpty()) {
                w.println(s);
            }
        }
        w.close();
    }
}
