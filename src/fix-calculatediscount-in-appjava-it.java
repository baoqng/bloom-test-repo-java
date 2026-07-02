public class App {
    public static double calculateDiscount(int quantity, double price) {
        if (quantity >= 10) {
            return price * quantity * 0.90;
        }
        return price * quantity;
    }
}