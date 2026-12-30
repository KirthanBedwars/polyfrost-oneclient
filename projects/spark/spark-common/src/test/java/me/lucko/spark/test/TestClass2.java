

package me.lucko.spark.test;

public class TestClass2 implements Runnable {

    @Override
    public void run() {
        while (true) {
            try {
                test();
            } catch (InterruptedException e) {
                return;
            }
        }
    }

    public void test() throws InterruptedException {
        for (int i = 0; i < 10; i++) {
            testA();
            Thread.sleep(100);
            testB();
        }
    }

    public void testA() throws InterruptedException {
        Thread.sleep(100);
    }

    public void testB() throws InterruptedException {
        Thread.sleep(100);

    }
}
