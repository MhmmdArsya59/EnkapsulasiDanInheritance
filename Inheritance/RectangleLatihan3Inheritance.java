package pertemuan7.Inheritance;

public class RectangleLatihan3Inheritance extends ShapeLatihan3Inheritance {
    private double width;
    private double height;

    public RectangleLatihan3Inheritance(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public double area() {
        return width * height;
    }

    @Override
    public String getName() {
        return "Persegi Panjang";
    }
}
