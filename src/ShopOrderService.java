public class ShopOrderService {
    public void createOrder(String userEmail, String productName) {
        System.out.println("Creating order for user " + userEmail);
    }
    public void addProduct(String name, double price) {
        System.out.println("Adding product " + name);
    }
        public void payOrder(long orderId) {
        System.out.println("Paying order " + orderId);
        }
}
