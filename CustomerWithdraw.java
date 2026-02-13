public class CustomerWithdraw {

    public static void main(String[] args) {

        Account sharedAccount = new Account();  

        WithdrawThread c1 = new WithdrawThread(sharedAccount, "Customer 1", 600);
        WithdrawThread c2 = new WithdrawThread(sharedAccount, "Customer 2", 500);
        WithdrawThread c3 = new WithdrawThread(sharedAccount, "Customer 3", 300);

        c1.start();
        c2.start();
        c3.start();
    }
}

class Account {
    private int balance = 1000;  

    public synchronized void withdraw(String customerName, int amount) {
        System.out.println(customerName + " is trying to withdraw: " + amount);

        if (balance >= amount) {
            System.out.println("Processing withdrawal for " + customerName);
            try {
                Thread.sleep(1000);  
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            balance -= amount;
            System.out.println(customerName + " completed withdrawal. Remaining balance: " + balance);
        } else {
            System.out.println("Insufficient balance for " + customerName + ". Current balance: " + balance);
        }
    }
}

class WithdrawThread extends Thread {
    private Account account;
    private String customerName;
    private int amount;

    public WithdrawThread(Account account, String customerName, int amount) {
        this.account = account;
        this.customerName = customerName;
        this.amount = amount;
    }

    public void run() {
        account.withdraw(customerName, amount);
    }
}

