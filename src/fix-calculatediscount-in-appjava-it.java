public class App {
    public static double calculateDiscount(double price, int quantity) {
        if (quantity >= 10) {
            return price * quantity * 0.90;
        }
        return price * quantity;
    }
}