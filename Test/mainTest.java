public class mainTest {
    public static void main(String args[]){
        /*System.out.print("Hello   ");
        System.out.print(Thread.currentThread().getName());*/

      /*   world testWorld = new world();
        testWorld.start(); */

        world2 testWorld = new world2(); // new
        Thread t1 = new Thread(testWorld); // runnable
        t1.start(); 
        

        for(; ;){
            System.out.println("hello");
        }
    }
}
