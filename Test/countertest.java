public class countertest {

    public static void main(String[] args) {

        counter counter = new counter();

        MyCounterThread t1 = new MyCounterThread(counter);
        MyCounterThread t2 = new MyCounterThread(counter);

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Final count: " + counter.getCount());
    }
}