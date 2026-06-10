package Abstraction;

public class Cube extends Shape3D{
    @Override
    public double calculateVolume(double r) {
        return r * r * r;
    }

    @Override
    public double calculateSurfaceArea(double r) {
        return 6 * r * r;
    }
}
