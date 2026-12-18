public class Q6_ElectricityBillingSystem {
    static double pricePerUnit = 5.50;

    int consumerNumber;
    double unitsConsumed;

    Q6_ElectricityBillingSystem(int consumerNumber, double unitsConsumed) {
        this.consumerNumber = consumerNumber;
        this.unitsConsumed = unitsConsumed;
    }

    static void setPricePerUnit(double newPrice) {
        pricePerUnit = newPrice;
    }

    static double calculateBill(double units) {
        return units * pricePerUnit;
    }

    void displayBill() {
        System.out.printf("Consumer: %d, Units: %.2f, Rate: Rs. %.2f, Bill: Rs. %.2f%n",
                consumerNumber, unitsConsumed, pricePerUnit, calculateBill(unitsConsumed));
    }

    public static void main(String[] args) {
        Q6_ElectricityBillingSystem c1 = new Q6_ElectricityBillingSystem(201, 100);
        Q6_ElectricityBillingSystem c2 = new Q6_ElectricityBillingSystem(202, 250);

        System.out.println("Before rate revision:");
        c1.displayBill();
        c2.displayBill();

        setPricePerUnit(6.25);

        System.out.println("\\nAfter rate revision:");
        c1.displayBill();
        c2.displayBill();

        System.out.printf("Bill for 80 units without a consumer object: Rs. %.2f%n",
                calculateBill(80));
    }
}
