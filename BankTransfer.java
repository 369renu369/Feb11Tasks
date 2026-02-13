public class BankTransfer {

    static class Account {
        private int balance = 1000;

        public void withdraw(int amount) {
            balance -= amount;
        }

        public void deposit(int amount) {
            balance += amount;
        }

        public int getBalance() {
            return balance;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        final Account accountA = new Account();
        final Account accountB = new Account();

        Thread thread1 = new Thread(() -> {
            synchronized (accountA) {
                System.out.println("Thread1 locked Account A");
                try { Thread.sleep(100); } catch (InterruptedException e) {}
                synchronized (accountB) {
                    System.out.println("Thread1 locked Account B");
                    accountA.withdraw(100);
                    accountB.deposit(100);
                }
            }
        });

        Thread thread2 = new Thread(() -> {
            synchronized (accountB) {
                System.out.println("Thread2 locked Account B");
                try { Thread.sleep(100); } catch (InterruptedException e) {}
                synchronized (accountA) {
                    System.out.println("Thread2 locked Account A");
                    accountB.withdraw(200);
                    accountA.deposit(200);
                }
            }
        });

        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();

        System.out.println("Final balances: Account A = " + accountA.getBalance() +
                           ", Account B = " + accountB.getBalance());

        System.out.println("\n--- Fixing Deadlock with Lock Ordering ---");

        Thread thread3 = new Thread(() -> transfer(accountA, accountB, 100));
        Thread thread4 = new Thread(() -> transfer(accountB, accountA, 200));

        thread3.start();
        thread4.start();

        thread3.join();
        thread4.join();

        System.out.println("Final balances after fix: Account A = " + accountA.getBalance() +
                           ", Account B = " + accountB.getBalance());
    }

    public static void transfer(Account from, Account to, int amount) {
        Account firstLock = from.hashCode() < to.hashCode() ? from : to;
        Account secondLock = from.hashCode() < to.hashCode() ? to : from;

        synchronized (firstLock) {
            System.out.println(Thread.currentThread().getName() + " locked first account");
            try { Thread.sleep(50); } catch (InterruptedException e) {}
            synchronized (secondLock) {
                System.out.println(Thread.currentThread().getName() + " locked second account");
                from.withdraw(amount);
                to.deposit(amount);
            }
        }
    }
}

