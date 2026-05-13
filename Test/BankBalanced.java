import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class BankBalanced {
    private int balance =100;
    private final Lock lock = new ReentrantLock(); // ReentrantLock ou
    public  void withdraw(int amount){
         System.out.println(Thread.currentThread().getName() + " is trying to withdraw: " + amount);
       /*  if(balance >= amount){
            System.out.println(Thread.currentThread().getName() + " Processing withdrawal" + amount);

            try {
                Thread.sleep(10000); // Simulate time taken to process withdrawal
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            balance -= amount;
            System.out.println(Thread.currentThread().getName() + " Withdrawal successful. Remaining Balance: " + balance);
        } else {
            System.out.println("Insufficient funds. Current Balance: " + balance);
        }*/




        try{
            if(lock.tryLock(1000, TimeUnit.MILLISECONDS)){

                if(balance >= amount){
                    System.out.println(Thread.currentThread().getName() + " Processing withdrawal" + amount);

                    try {
                        Thread.sleep(10000); // Simulate time taken to process withdrawal
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt(); // Restore interrupted status
                    } finally {
                        lock.unlock();
                    }
                    balance -= amount;
                    System.out.println(Thread.currentThread().getName() + " Withdrawal successful. Remaining Balance: " + balance);
                } else {
                    System.out.println("Insufficient funds. Current Balance: " + balance);
                }
                
            }else{
                System.out.println(Thread.currentThread().getName() + " Could not acquire lock, skipping withdrawal.");
            }
        }catch (Exception e){
            Thread.currentThread().interrupt(); // Restore interrupted status
    }
}
}
