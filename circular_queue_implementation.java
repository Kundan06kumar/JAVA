public class CircularQueue {
    static int[] queue = new int[5];
    static int front = 0, rear = -1, size = 0;

    static void add(int value) {
        if (size == queue.length) {
            System.out.println("Queue Full");
            return;
        }

        rear = (rear + 1) % queue.length;
        queue[rear] = value;
        size++;
    }

    static void remove() {
        if (size == 0) {
            System.out.println("Queue Empty");
            return;
        }

        System.out.println("Removed: " + queue[front]);
        front = (front + 1) % queue.length;
        size--;
    }

    public static void main(String[] args) {
        add(10);
        add(20);
        add(30);

        remove();
        remove();
    }
}
