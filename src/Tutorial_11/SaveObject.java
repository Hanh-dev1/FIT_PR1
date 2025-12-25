package Tutorial_11;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class SaveObject {
    public static void main (String[] args) throws IOException {
        ArrayList<String> data = new ArrayList<>();
        data.add("Harry Potter");
        data.add("Doraemon");
        data.add("Naruto");

        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("data.bin"));
        oos.writeObject(data);
        System.out.println("Saved ArrayList to the file data.bin");
    }
}
