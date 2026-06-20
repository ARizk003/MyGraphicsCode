package Book.CH3.ThreadExample;

import Book.CH3.ThreadExample.ThreadExample;

import java.util.Timer;

public class TimerExample {
    public static void main(String[] args) {
        Timer alarm = new Timer();
        TaskExample te = new TaskExample();

        alarm.scheduleAtFixedRate(te, 0, 2000);

    }
}
