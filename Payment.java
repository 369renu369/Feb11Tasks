import java.util.Random;

public class Payment {

    public static void main(String[] args) { 
        Thread payment1 = new Thread(new PaymentTask("Payment 1"));
        Thread payment2 = new Thread(new PaymentTask("Payment 2"));
        Thread payment3 = new Thread(new PaymentTask("Payment 3"));
  
        payment1.start();
        payment2.start();
        payment3.start();
    }
}

class PaymentTask implements Runnable {
    private String paymentName;
    private Random random = new Random();

    public PaymentTask(String paymentName) {
        this.paymentName = paymentName;
    }

    @Override
    public void run() {
        try {
            
            int sleepTime = 1000 + random.nextInt(2000); 
            Thread.sleep(sleepTime);
            System.out.println(paymentName + " completed after " + (sleepTime / 1000.0) + " seconds");
        } catch (InterruptedException e) {
            System.out.println(paymentName + " interrupted");
        }
    }
}

