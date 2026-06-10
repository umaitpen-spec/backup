public class Main {
    static void main() throws Exception {
        ProcessBuilder pb = new ProcessBuilder(
                "vlc",
                "-I", "dummy",
                videoPath,
                "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-1.mp3",
                "--play-and-exit"
        );
        pb.start();
//        String srcPath = "/home/zs-gsch07/Documents/5 Types of Authendication.txt";
//        FileInputStream fis = new FileInputStream(srcPath);
//        FileOutPutStream fos = new FileOutPutStream("test.txt");
//        int value = fis.read();
//        while(value != -1)
//        {
//            fos.write(value);
//            value = fis.read();
//        }
//        System.out.println("File copied");

       //Runtime rt = Runtime.getRuntime();
        //rt.exec("notepad"); // Windows example
    }
}