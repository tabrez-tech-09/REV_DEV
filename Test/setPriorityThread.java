public class setPriorityThread extends Thread {

    public setPriorityThread(String name){
        super(name);
    }

    @Override
    public void run(){
        for(int i=0; i<5; i++){
            String a = "";
            for(int j=0; j<10; j++){
                a += j;
            }
            System.out.println(Thread.currentThread().getName() + " priority" + Thread.currentThread().getName()  + " count" + i );
            try {
                Thread.sleep(100);
            } catch (Exception e) {
            }
        }
    }
    public static void main(String args[]) throws Exception {
        setPriorityThread t1 = new setPriorityThread("High");
        setPriorityThread t2 = new setPriorityThread("meduin");
        setPriorityThread t3 = new setPriorityThread("low");

        t3.setPriority(Thread.MIN_PRIORITY);
        t2.setPriority(Thread.NORM_PRIORITY);
        t1.setPriority(Thread.MAX_PRIORITY);

        t1.start();
        t2.start();
        t3.start();




    }
}
