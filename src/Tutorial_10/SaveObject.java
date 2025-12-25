package Tutorial_10;

import java.io.*;
import java.util.*;

public class SaveObject {
    public static void main (String[] args) throws IOException {
        ArrayList<String> data = new ArrayList<>();
        data.add("Harry Potter");
        data.add("ORV");
        data.add("Naruto");

        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("data.bin"));
        oos.writeObject(data);
        System.out.println("Saved ArrayList to the file data.bin");
    }
}
