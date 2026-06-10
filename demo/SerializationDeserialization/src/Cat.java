import java.io.Serializable;

public class Cat implements Serializable {
    String color;
    transient int age;

    public Cat(String color, int age) {
        this.color = color;
        this.age = age;
    }
}
