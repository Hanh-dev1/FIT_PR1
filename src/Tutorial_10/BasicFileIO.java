package Tutorial_10;

import java.io.*;
import java.util.*;

public class BasicFileIO {
    public static void main (String[] args) throws Exception {
        //Write to file
        File fis = new File("hello.txt");
        PrintWriter w = new PrintWriter(fis);
        w.println(("Hello, world!"));
        w.close();
        //Read from file
        Scanner sc = new Scanner(fis);
        //hasNext() -> kiểm tra xem có nội dung tiếp theo ko
        //hasInt()
        while(sc.hasNext()) {
            System.out.println(sc.nextLine());
        }
    }
}
