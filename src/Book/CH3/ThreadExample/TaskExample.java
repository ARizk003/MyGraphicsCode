package Book.CH3.ThreadExample;

import java.util.TimerTask;


public class TaskExample extends TimerTask {
    @Override
    public void run() {
        System.out.println("Wake up!!!");
    }
}



