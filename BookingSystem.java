class BookingSystem {

    private int availableTickets = 10;

    
    public void bookTicket(String user) {
        if (availableTickets > 0) { 
            System.out.println(user + " is trying to book a ticket. Available: " + availableTickets);
            try {
                
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            availableTickets--; 
            System.out.println(user + " successfully booked a ticket. Remaining: " + availableTickets);
        } else {
            System.out.println(user + " failed to book a ticket. Sold out!");
        }
    }

    public synchronized void bookTicketSync(String user) {
        if (availableTickets > 0) { 
            System.out.println(user + " is trying to book a ticket. Available: " + availableTickets);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            availableTickets--;
            System.out.println(user + " successfully booked a ticket. Remaining: " + availableTickets);
        } else {
            System.out.println(user + " failed to book a ticket. Sold out!");
        }
    }

    public static void main(String[] args) {
        BookingSystem system = new BookingSystem();

        System.out.println("=== Booking without synchronization ===");
        Thread[] threads = new Thread[5];
        for (int i = 0; i < 5; i++) {
            String user = "User" + (i + 1);
            threads[i] = new Thread(() -> system.bookTicket(user));
            threads[i].start();
        }

        for (Thread t : threads) {
            try {
                t.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        system.availableTickets = 10;

        System.out.println("\n=== Booking with synchronization ===");
        Thread[] threadsSync = new Thread[5];
        for (int i = 0; i < 5; i++) {
            String user = "User" + (i + 1);
            threadsSync[i] = new Thread(() -> system.bookTicketSync(user));
            threadsSync[i].start();
        }

        for (Thread t : threadsSync) {
            try {
                t.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

