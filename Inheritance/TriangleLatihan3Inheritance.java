package pertemuan7.Inheritance;

public class TriangleLatihan3Inheritance extends ShapeLatihan3Inheritance {
    private double base;
    private double height;

    public TriangleLatihan3Inheritance(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    public double area() {
        return 0.5 * base * height;
    }

    @Override
    public String getName() {
        return "Segitiga";
    }
}

