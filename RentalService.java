public class RentalService {

    public double calculateCharges(Vehicle vehicle, int days) {
        return vehicle.rentPerDay * days;
    }

}
