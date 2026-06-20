package Book.CH3.ThreadExample;

public class ThreadExample {
    public static void main(String[] args) {
        RunnableExample re = new RunnableExample();
        Thread t = new Thread(re);
        t.start();
    }
}
