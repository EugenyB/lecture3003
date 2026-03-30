package lecture3003;

public class MyThread implements Runnable {

    private String name;

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public void run() {
        System.out.println("Hello from the thread " + this.getName());
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Goodbye from thread");
    }
}
