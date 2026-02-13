public class Ecommerce {

    
    static class Order implements Runnable {

        private int orderId;

        public Order(int orderId) {
            this.orderId = orderId;
        }

        @Override
        public void run() {
            validateOrder();
            processPayment();
            completeOrder();
        }

        private void validateOrder() {
            System.out.println(Thread.currentThread().getName() +
                    " - Validating Order #" + orderId);
            sleep(1000);
        }

        private void processPayment() {
            System.out.println(Thread.currentThread().getName() +
                    " - Processing Payment for Order #" + orderId);
            sleep(1500);
        }

        private void completeOrder() {
            System.out.println(Thread.currentThread().getName() +
                    " - Order #" + orderId + " Completed");
        }

        private void sleep(int milliseconds) {
            try {
                Thread.sleep(milliseconds);
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted");
            }
        }
    }

    
    public static void main(String[] args) {

        for (int i = 1; i <= 5; i++) {
            Thread thread = new Thread(new Order(i));
            thread.setName("Order-Thread-" + i);  
            thread.start();
        }

        System.out.println("All orders are being processed concurrently...");
    }
}

