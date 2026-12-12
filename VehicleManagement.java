import java.util.ArrayList;

public class VehicleManagement {

    ArrayList<Vehicle> vehicles = new ArrayList<>();

    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
        System.out.println("Vehicle added successfully!");
    }

    public void displayVehicles() {
        for (Vehicle v : vehicles) {
            v.displayDetails();
            System.out.println("--------------------");
        }
    }
}
