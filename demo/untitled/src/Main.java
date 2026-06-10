import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class Main {
    static void main() throws Exception {
        //Bufferded Input Stream


        //Time taken to read a file
        String srcPath = "/home/zs-gsch07/Pictures/Screenshots/Screenshot from 2025-03-12 15-11-20.png";

        FileInputStream fis = new FileInputStream(srcPath);
        BufferedInputStream bis = new BufferedInputStream(fis);
        long t1 = System.currentTimeMillis();
        //int value = fis.read();
        int value = bis.read();
        while(value != -1)
        {
            value = bis.read();
            //value = fis.read();
        }
        long t2 = System.currentTimeMillis();
        System.out.println("Time taken: " + (t2-t1) + " milli seconds");
//        Runtime.getRuntime().exec("xdg-open test.txt");


       //Read from a keyboard and write to a file

//        FileOutputStream fos = new FileOutputStream("test3.txt");
//        int value = System.in.read();
//        while(value != -1)
//        {
//            fos.write(value);
//            value = System.in.read();
//        }
//        System.out.println("From KeyBoard copied");
//        Runtime.getRuntime().exec("xdg-open test3.txt");
//        System.in.close();
        //ctrl+D works to stop the file

        //Read from a byte array and to write to a file
//        byte[] b1 = "Uma like software Programming".getBytes();
//        ByteArrayInputStream bais = new ByteArrayInputStream(b1);
//        FileOutputStream fos = new FileOutputStream("test2.txt");
//        int value = bais.read();
//        while(value != -1)
//        {
//            fos.write(value);
//            value = bais.read();
//        }
//        System.out.println("File copied");
//        Runtime.getRuntime().exec("xdg-open test2.txt");



        //Read Input Stream
//        String srcPath = "/home/zs-gsch07/Documents/5 Types of Authendication.txt";
//        FileInputStream fis = new FileInputStream(srcPath);
//        FileOutputStream fos = new FileOutputStream("test.txt");
//        int value = fis.read();
//        while(value != -1)
//        {
//            fos.write(value);
//            value = fis.read();
//        }
//        System.out.println("File copied");
//        Runtime.getRuntime().exec("xdg-open test.txt");
        //fos.close();
    }
}
