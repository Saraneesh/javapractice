public class Q5_OnlineShoppingCart {
    static int totalProductsInAllCarts = 0;

    String customerName;
    int productsInCart = 0;

    Q5_OnlineShoppingCart(String customerName) {
        this.customerName = customerName;
    }

    void addProducts(int quantity) {
        if (quantity > 0) {
            productsInCart += quantity;
            totalProductsInAllCarts += quantity;
        }
    }

    void displayCart() {
        System.out.println(customerName + " has " + productsInCart + " product(s) in the cart.");
    }

    static void displayOverallProductCount() {
        System.out.println("Products in all carts: " + totalProductsInAllCarts);
    }

    public static void main(String[] args) {
        Q5_OnlineShoppingCart c1 = new Q5_OnlineShoppingCart("Arun");
        Q5_OnlineShoppingCart c2 = new Q5_OnlineShoppingCart("Bala");
        Q5_OnlineShoppingCart c3 = new Q5_OnlineShoppingCart("Cathy");

        c1.addProducts(3);
        c2.addProducts(2);
        c3.addProducts(5);

        c1.displayCart();
        c2.displayCart();
        c3.displayCart();
        displayOverallProductCount();
    }
}
