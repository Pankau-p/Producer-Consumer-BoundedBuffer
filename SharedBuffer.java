public class SharedBuffer {
    static final int SIZE = 5;

    String[] buf = new String[SIZE];
    int count = 0;
    int out = 0;

    public synchronized void push(String item) {
        while (count == SIZE) {
            try {
                wait();
            } catch (InterruptedException ei) {
            }
        }
        buf[count % SIZE] = item;
        count++;
        notifyAll();
    }

    public synchronized String pop() {
        while (count == 0) {
            try {
                wait();
            } catch (InterruptedException ei) {
            }
        }
        String nextLine = buf[out % SIZE];
        out++;
        count--;
        notifyAll();
        return nextLine;
    }
}