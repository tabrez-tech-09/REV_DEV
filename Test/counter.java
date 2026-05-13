public class counter {
    private int count = 0;

    public  void increment() {   //  public synchronized  void increment() synchronized method, chỉ cho phép một thread truy cập vào phương thức này tại một thời điểm
        synchronized (this) {
            count++;
        }         // block synchronized 
    } 

    public int getCount() {
        return count;
    }
}