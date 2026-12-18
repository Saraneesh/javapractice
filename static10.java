public class Q10_ProductInventoryManagement {
    static double taxPercentage = 18.0;

    int productId;
    String name;
    double price;

    Q10_ProductInventoryManagement(int productId, String name, double price) {
        this.productId = productId;
        this.name = name;
        this.price = price;
    }

    static void setTaxPercentage(double newTaxPercentage) {
        taxPercentage = newTaxPercentage;
    }

    static double calculateFinalPrice(double price) {
        return price + (price * taxPercentage / 100.0);
    }

    void display() {
        System.out.printf("ID: %d, Product: %s, Base price: Rs. %.2f, Tax: %.2f%%, Final price: Rs. %.2f%n",
                productId, name, price, taxPercentage, calculateFinalPrice(price));
    }

    public static void main(String[] args) {
        Q10_ProductInventoryManagement p1 =
                new Q10_ProductInventoryManagement(1, "Keyboard", 1000);
        Q10_ProductInventoryManagement p2 =
                new Q10_ProductInventoryManagement(2, "Mouse", 500);
        Q10_ProductInventoryManagement p3 =
                new Q10_ProductInventoryManagement(3, "Monitor", 8000);

        System.out.println("Before tax revision:");
        p1.display();
        p2.display();
        p3.display();

        setTaxPercentage(12.0);

        System.out.println("\\nAfter tax revision:");
        p1.display();
        p2.display();
        p3.display();

        System.out.printf("Final price for Rs. 2000 without a product object: Rs. %.2f%n",
                calculateFinalPrice(2000));
    }
}
