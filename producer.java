class Producer implements Runnable {
    SharedBuffer buffer;
    int num = 0;
    Producer(SharedBuffer buffer) {
        this.buffer = buffer;
    }

    public void run() {
        while (true) {
            String nextLine = "this is line" + num + " for the consumer.";
            num++;
            buffer.push(nextLine);
        }
    }
}