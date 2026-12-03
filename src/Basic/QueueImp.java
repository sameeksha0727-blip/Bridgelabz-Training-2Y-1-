package Queue.Basic;

public class QueueImp {
    int[] arr = new int[5];
    int front;
    int rear;
    int size;

    public void enqueue(int data) {
        if (rear == arr.length) {
            System.out.println("Queue is full");
            return;
        }

        arr[rear] = data;
        rear++;
        size++;
    }

    public void display() {
        for (int i = front; i < rear; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public void deQueue() {
        if (size == 0) {
            System.out.println("Queue is empty");
            return;
        }

        System.out.println("Element removed: " + arr[front]);
        front++;
        size--;
    }

    public static void main(String[] args) {
        QueueImp q1 = new QueueImp();

        q1.enqueue(10);
        q1.enqueue(20);
        q1.enqueue(30);

        q1.display();

        q1.deQueue();

        q1.display();
    }
}
