package pertemuan7.Inheritance;

public class MotorcycleLatihan1Inheritance extends VehicleLatihan1Inheritance {
    public MotorcycleLatihan1Inheritance(String brand) {
        super(brand);
    }

    @Override
    void start() {
        System.out.println(brand + " motor dinyalakan dengan kunci!");
    }
}
