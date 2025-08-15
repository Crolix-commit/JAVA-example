import java.util.Scanner;

class Node {
    int data;
    Node next;

    // Constructor to create a new linked list node
    public Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class Queue {
    Node front, rear;

    public Queue() {
        this.front = this.rear = null;
    }

    // Method to add a key to the queue
    void enqueue(int key) {
        // Create a new linked list node
        Node newNode = new Node(key);

        // If queue is empty, then new node is front and rear both
        if (this.rear == null) {
            this.front = this.rear = newNode;
            System.out.println(key + " enqueued to queue.");
            return;
        }

        // Add the new node at the end of queue and change rear
        this.rear.next = newNode;
        this.rear = newNode;
        System.out.println(key + " enqueued to queue.");
    }

    // Method to remove a key from the queue
    int dequeue() {
        // If queue is empty, return -1
        if (this.front == null) {
            System.out.println("Queue is empty, cannot dequeue.");
            return -1;
        }

        // Store previous front and move front one node ahead
        Node temp = this.front;
        this.front = this.front.next;

        // If front becomes NULL, then change rear also as NULL
        if (this.front == null) {
            this.rear = null;
        }

        System.out.println(temp.data + " dequeued from queue.");
        return temp.data;
    }

    // Method to display the front item of the queue
    int peek() {
        if (this.front != null) {
            System.out.println("Front item is " + this.front.data);
            return this.front.data;
        } else {
            System.out.println("Queue is empty.");
            return -1;
        }
    }

    // Method to display the current state of the queue
    void displayQueue() {
        if (front == null) {
            System.out.println("Queue is empty.");
            return;
        }
        Node temp = front;
        System.out.print("Queue: ");
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }
}

public class LinkedListQueue {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Queue queue = new Queue();

        boolean exit = false;

        while (!exit) {
            System.out.println("\nQueue Operations:");
            System.out.println("1. Enqueue");
            System.out.println("2. Dequeue");
            System.out.println("3. Peek");
            System.out.println("4. Display Queue");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter value to enqueue: ");
                    int value = scanner.nextInt();
                    queue.enqueue(value);
                    break;
                case 2:
                    queue.dequeue();
                    break;
                case 3:
                    queue.peek();
                    break;
                case 4:
                    queue.displayQueue();
                    break;
                case 5:
                    exit = true;
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }

        scanner.close();
    }
}