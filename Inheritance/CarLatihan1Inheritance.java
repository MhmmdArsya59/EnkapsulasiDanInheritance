package pertemuan7.Inheritance;

public class CarLatihan1Inheritance extends VehicleLatihan1Inheritance {
    public CarLatihan1Inheritance(String brand) {
        super(brand); // panggil constructor milik Vehicle
    }

    @Override
    void start() {
        System.out.println(brand + " mobil dinyalakan dengan kunci!");
    }
}
