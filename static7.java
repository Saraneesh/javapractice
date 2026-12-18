public class Q7_VehicleRentalManagement {
    static int totalVehicles = 0;

    String registrationNumber;
    String vehicleType;

    Q7_VehicleRentalManagement(String registrationNumber, String vehicleType) {
        this.registrationNumber = registrationNumber;
        this.vehicleType = vehicleType;
        totalVehicles++;
    }

    void display() {
        System.out.println("Registration: " + registrationNumber + ", Type: " + vehicleType);
    }

    static boolean sameCategory(Q7_VehicleRentalManagement first,
                                Q7_VehicleRentalManagement second) {
        return first.vehicleType.equalsIgnoreCase(second.vehicleType);
    }

    static void displayVehicleCount() {
        System.out.println("Total registered vehicles: " + totalVehicles);
    }

    public static void main(String[] args) {
        Q7_VehicleRentalManagement v1 = new Q7_VehicleRentalManagement("TN01AB1234", "Car");
        Q7_VehicleRentalManagement v2 = new Q7_VehicleRentalManagement("TN02CD5678", "Bike");
        Q7_VehicleRentalManagement v3 = new Q7_VehicleRentalManagement("TN03EF9012", "Car");

        v1.display();
        v2.display();
        v3.display();
        displayVehicleCount();

        System.out.println("v1 and v2 same category? " + sameCategory(v1, v2));
        System.out.println("v1 and v3 same category? " + sameCategory(v1, v3));
    }
}
