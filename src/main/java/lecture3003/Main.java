package lecture3003;

public class Main {
    static void main() {
        new Main().run();
    }

    private void run() {
//        IntegralCalculator calculator = new IntegralCalculator(0, Math.PI, 100_000_000, this::myFunction);
//        long start = System.currentTimeMillis();
//        double res = calculator.calculate();
//        long end = System.currentTimeMillis();
//        System.out.println("res = " + res);
//        System.out.println("time = " + (end - start));
        double a = 0;
        double b = Math.PI;
        int n = 1000_000_000;

        int threads = 5000;

        long start = System.currentTimeMillis();
        double delta = (b-a)/threads;
        totalResult = 0;
        finished = 0;

        for (int i = 0; i < threads; i++) {
            double ai = a + i * delta;
            double bi = ai + delta;
//            new Thread(new RunnableCalculator(ai, bi, n/threads, this::myFunction, this)).start();
            Thread.startVirtualThread(new RunnableCalculator(ai, bi, n/threads, this::myFunction, this));
        }
        synchronized (this) {
            while (finished < threads) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        long end = System.currentTimeMillis();

        System.out.println("totalResult = " + totalResult);
        System.out.println("time = " + (end - start));
    }

    public double myFunction(double x) {
        return Math.sin(x);
    }

    public synchronized void sendResult(double v) {
        totalResult += v;
        finished++;
        notify();
    }

    private double totalResult = 0;
    private int finished = 0;
}
