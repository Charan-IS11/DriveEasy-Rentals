import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        VehicleManagement vm = new VehicleManagement();
        RentalService rs = new RentalService();

        Vehicle v1 = new Vehicle();
        v1.vehicleName = "Maruti Swift";
        v1.vehicleNumber = "KA01AB1234";
        v1.rentPerDay = 1500;

        Vehicle v2 = new Vehicle();
        v2.vehicleName = "Hyundai i20";
        v2.vehicleNumber = "KA02CD5678";
        v2.rentPerDay = 1800;

        vm.addVehicle(v1);
        vm.addVehicle(v2);

        System.out.println("\n===== VEHICLE RENTAL MANAGEMENT SYSTEM =====");
        System.out.println("1. View Vehicles");
        System.out.println("2. Book Vehicle");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        if (choice == 1) {
            vm.displayVehicles();

        } else if (choice == 2) {

            vm.displayVehicles();

            System.out.print("Enter vehicle number (1 or 2): ");
            int vehicleChoice = sc.nextInt();

            Vehicle selectedVehicle = null;

            if (vehicleChoice == 1) {
                selectedVehicle = v1;
            } else if (vehicleChoice == 2) {
                selectedVehicle = v2;
            }

            if (selectedVehicle == null) {
                System.out.println("Invalid vehicle choice!");
            } else {

                sc.nextLine();

                Customer c = new Customer();

                System.out.print("Enter customer name: ");
                c.customerName = sc.nextLine();

                System.out.print("Enter phone number: ");
                c.phoneNumber = sc.nextLine();

                System.out.print("Enter rental days: ");
                int days = sc.nextInt();

                if (days <= 0) {
                    System.out.println("Invalid number of days!");
                } else {
                    double amount = rs.calculateCharges(selectedVehicle, days);

                    System.out.println("\n===== BOOKING CONFIRMATION =====");
                    System.out.println("Customer: " + c.customerName);
                    System.out.println("Phone: " + c.phoneNumber);
                    System.out.println("Vehicle: " + selectedVehicle.vehicleName);
                    System.out.println("Rental Days: " + days);
                    System.out.println("Total Amount: Rs. " + amount);
                    System.out.println("Booking Successful!");
                }
            }

        } else {
            System.out.println("Invalid choice!");
        }

        sc.close();
    }
}
