public class Inventory {

    private int stock = 0;

    public void updateStock(int quantity) {
        
        synchronized (this) {
            stock += quantity;
            System.out.println(Thread.currentThread().getName() + " updated stock to: " + stock);
        }

        
        logUpdate(quantity);
    }

    
    private void logUpdate(int quantity) {
        try {
            Thread.sleep(50); 
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println(Thread.currentThread().getName() + " logged update of: " + quantity);
    }

    
    public static void main(String[] args) {
        Inventory inventory = new Inventory();

        Thread t1 = new Thread(() -> inventory.updateStock(10), "Thread-1");
        Thread t2 = new Thread(() -> inventory.updateStock(20), "Thread-2");
        Thread t3 = new Thread(() -> inventory.updateStock(5), "Thread-3");

        t1.start();
        t2.start();
        t3.start();
    }
}

