public class LoginTask extends Thread {

    private String userName;

    
    public LoginTask(String userName) {
        this.userName = userName;
    }

    @Override
    public void run() {
        try {
            System.out.println(userName + " login started at: " + System.currentTimeMillis());

            
            Thread.sleep(2000);

            System.out.println(userName + " login successful!");
        } catch (InterruptedException e) {
            System.out.println(userName + " interrupted.");
        }
    }

    public static void main(String[] args) {

        LoginTask[] threads = new LoginTask[10];

        
        for (int i = 0; i < 10; i++) {
            threads[i] = new LoginTask("User-" + (i + 1));

            
            System.out.println("Before start - " + threads[i].getName()
                    + " State: " + threads[i].getState());

            threads[i].start();

            
            System.out.println("After start - " + threads[i].getName()
                    + " State: " + threads[i].getState());
        }

        for (int i = 0; i < 10; i++) {
            try {
                threads[i].join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
  
            System.out.println("After completion - " + threads[i].getName()
                    + " State: " + threads[i].getState());
        }

        System.out.println("All users processed.");
    }
}
