public class Booking {
    int bookingId;
    Customer customer;
    Vehicle vehicle;
    int numberOfDays;
    double totalAmount;

    void displayBooking() {
        System.out.println("Booking ID: " + bookingId);
        System.out.println("Customer: " + customer.customerName);
        System.out.println("Vehicle: " + vehicle.vehicleName);
        System.out.println("Number of Days: " + numberOfDays);
        System.out.println("Total Amount: Rs. " + totalAmount);
    }
}
