package pertemuan7.Inheritance;

public class CircleLatihan3Inheritance extends ShapeLatihan3Inheritance {
    private double radius;

    public CircleLatihan3Inheritance(double radius) {
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public String getName() {
        return "Lingkaran";
    }
}
