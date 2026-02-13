public class CompanyGenerating {

    
    static class SalesReport extends Thread {
        public void run() {
            try {
                System.out.println("Sales report generation started...");
                Thread.sleep(2000);
                System.out.println("Sales report completed.");
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    static class InventoryReport extends Thread {
        public void run() {
            try {
                System.out.println("Inventory report generation started...");
                Thread.sleep(3000);
                System.out.println("Inventory report completed.");
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    static class ProfitReport extends Thread {
        public void run() {
            try {
                System.out.println("Profit report generation started...");
                Thread.sleep(2500);
                System.out.println("Profit report completed.");
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {

        SalesReport sales = new SalesReport();
        InventoryReport inventory = new InventoryReport();
        ProfitReport profit = new ProfitReport();

        sales.start();
        inventory.start();
        profit.start();

        try {
            sales.join();
            inventory.join();
            profit.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("All reports completed");
    }
}

