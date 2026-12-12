public class Rental {
    Customer customer;
    Vehicle vehicle;
    int numberOfDays;

    double calculateRent() {
        return vehicle.rentPerDay * numberOfDays;
    }
}
