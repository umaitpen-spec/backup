import java.io.*;

public class SerializationDemo{
    static void main() throws IOException {
        System.out.println("Serialization Demo");
        Cat c1 = new Cat("black",3);
        Cat c2 = new Cat("Green",2);
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try {
            fos = new FileOutputStream("cat.txt");
            oos = new ObjectOutputStream(fos);
            oos.writeObject(c1);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        finally {
            fos.close();
            oos.close();
        }
        System.out.println("Serialization Completed");
    }
}
