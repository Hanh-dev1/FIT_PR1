package Tutorial_11;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;

public class LoadObject {
    public static void main (String[] args) throws IOException, ClassNotFoundException {
        ObjectInputStream input = new ObjectInputStream(new FileInputStream("data.bin"));
        Object obj = input.readObject();
        ArrayList<String> data = (ArrayList<String>) obj;
        System.out.println("Read data from data.bin");
        for(int i = 0; i < data.size(); i++) {
            System.out.println((i+1) + ", " + data.get(i));
        }
    }
}
