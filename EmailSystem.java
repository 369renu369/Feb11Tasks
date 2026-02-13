public class EmailSystem {

    
    public static void sendEmail(String recipient, String message) {
        
        try {
            Thread.sleep(3000); 
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Email sent to " + recipient + ": " + message);
    }

    public static void main(String[] args) {
        String customerEmail = "customer@example.com";
        String orderDetails = "Order #12345 confirmed.";

        Thread emailThread = new Thread(() -> sendEmail(customerEmail, orderDetails));
        emailThread.start();

        System.out.println("Order processed successfully!");
        System.out.println("Order confirmation printed immediately.");

    }
}

