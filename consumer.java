class Consumer implements Runnable {
    SharedBuffer buffer;
    int num = 0;
    Consumer(SharedBuffer buffer) {
        this.buffer = buffer;
    }

    public void run() {
        while (true) {
            String nextLine = buffer.pop();
            System.out.println("Consumed: " + nextLine);
        }
    }
}