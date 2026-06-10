package Abstraction;

public class Sphere extends Shape3D{
    @Override
    public double calculateVolume(double r) {
        return ((double) 4 /3) * Shape3D.PI * (r * r * r);
    }

    @Override
    public double calculateSurfaceArea(double r) {
        return 4 * Shape3D.PI * (r * r);
    }
}
