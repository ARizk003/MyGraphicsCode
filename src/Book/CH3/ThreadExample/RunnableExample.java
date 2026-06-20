package Book.CH3.ThreadExample;

import java.util.TimerTask;

public class RunnableExample implements Runnable {

    @Override
    public void run() {
        while (true) {
            System.out.println("Wake Up!!!");
            try {
                Thread.sleep(2000);
            } catch (Exception e) {
            }
        }
    }
}

