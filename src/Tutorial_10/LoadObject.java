package Tutorial_10;

import java.io.*;
import java.util.*;

public class LoadObject {
    public static void main (String[] args) throws IOException, ClassNotFoundException {
        ArrayList<String> data = new ArrayList<>();
        data.add("Harry Potter");
        data.add("ORV");
        data.add("Naruto");

        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("data.bin"));
        oos.writeObject(data);
        oos.close();

        ObjectInputStream input = new ObjectInputStream(new FileInputStream("data.bin"));
        data = (ArrayList<String>) input.readObject();
        System.out.println("Read data from data.bin");
        for(int i = 0; i < data.size(); i++) {
            System.out.println((i+1) + ", " + data.get(i));
        }
    }
}
