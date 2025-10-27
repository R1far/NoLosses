public class InterferenceThread extends Thread {
    private final InterferenceExample checker;
    private static int i;

    InterferenceThread(InterferenceExample checker) {
        this.checker = checker;
    }

    private static synchronized void increment() {
        i++;
    }

    int getI() {
        return i;
    }

    public synchronized void run() {
        while (!checker.stop()) {
            increment();
        }
    }
}
