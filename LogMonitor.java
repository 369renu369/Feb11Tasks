public class LogMonitor {

    public static void main(String[] args) {
        Thread logScanner = new Thread(new LogScannerTask(), "LogScannerThread");

        logScanner.start();

        try {
            while (logScanner.isAlive()) {
                System.out.println("Main: LogScannerThread state = " + logScanner.getState());
                Thread.sleep(1000); 
            }
            System.out.println("Main: LogScannerThread has finished execution.");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

class LogScannerTask implements Runnable {
    private int cycles = 3; 

    @Override
    public void run() {
        try {
            for (int i = 1; i <= cycles; i++) {
                System.out.println(Thread.currentThread().getName() + " is scanning logs... Cycle " + i);
                
                Thread.sleep(5000);
                
                System.out.println(Thread.currentThread().getName() + " finished cycle " + i);
            }
        } catch (InterruptedException e) {
            System.out.println(Thread.currentThread().getName() + " interrupted");
        }
    }
}

