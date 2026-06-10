import java.io.*;

public class DeSerialization {
    static void main() throws IOException,ClassNotFoundException {
        try (FileInputStream fis = new FileInputStream("cat.txt");
             ObjectInputStream ois = new ObjectInputStream(fis)) {

            // Cast the returned object to the specific class
            Cat myObj = (Cat) ois.readObject();
            System.out.println(myObj.color);
            System.out.println(myObj.age);

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
