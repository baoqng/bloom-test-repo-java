public class App {
    
    /**
     * Calculates the total price with bulk discount applied.
     * Applies a 10% discount when quantity is 10 or more.
     * 
     * @param price the unit price
     * @param quantity the number of items
     * @return the total price after discount calculation
     */
    public static double calculateDiscount(double price, int quantity) {
        if (quantity >= 10) {
            return price * quantity * 0.90;
        } else {
            return price * quantity;
        }
    }
    
    public static void main(String[] args) {
        // Example usage
        double price = 100.0;
        
        System.out.println("Price: " + price);
        System.out.println("Quantity 5: " + calculateDiscount(price, 5));
        System.out.println("Quantity 10: " + calculateDiscount(price, 10));
        System.out.println("Quantity 15: " + calculateDiscount(price, 15));
    }
}