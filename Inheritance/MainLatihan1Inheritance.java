package pertemuan7.Inheritance;

public class MainLatihan1Inheritance {
    public static void main(String[] args) {
        VehicleLatihan1Inheritance[] vehicles = {
            new CarLatihan1Inheritance("Toyota"),
            new MotorcycleLatihan1Inheritance("Honda"),
            new CarLatihan1Inheritance("Mazda"),
            new MotorcycleLatihan1Inheritance("Yamaha")
        };

        for (VehicleLatihan1Inheritance v : vehicles) {
            v.start();
        }
    }
}
