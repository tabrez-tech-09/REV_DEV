public class MyCounterThread extends Thread {

    private final counter Counter;

    public MyCounterThread(counter Counter) {
        this.Counter = Counter;
    }

    @Override
    public void run() {
        for (int i = 0; i < 1000; i++) {
            Counter.increment();
        }
    }
}
