import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

// Step 6: Declare another class DoubleLinkedList
class DoubleLinkedList {
    private Node first, last;

    // Node class for doubly linked list
    private class Node {
        int data;
        Node next, prev;

        Node(int data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }

    // Step 8: Create a method to insert elements in front
    public void insertFront(int data) {
        Node newNode = new Node(data);
        if (first == null) {
            first = last = newNode;
        } else {
            newNode.next = first;
            first.prev = newNode;
            first = newNode;
        }
    }

    // Step 8: Create a method to insert elements at rear
    public void insertRear(int data) {
        Node newNode = new Node(data);
        if (last == null) {
            first = last = newNode;
        } else {
            last.next = newNode;
            newNode.prev = last;
            last = newNode;
        }
    }

    // Step 9: Delete operation to delete elements at front
    public void deleteFront() {
        if (first == null) {
            System.out.println("Deque is empty");
            return;
        }
        System.out.println("Deleted from front: " + first.data);
        first = first.next;
        if (first != null) {
            first.prev = null;
        } else {
            last = null; // Deque is now empty
        }
    }

    // Step 9: Delete operation to delete elements at rear
    public void deleteRear() {
        if (last == null) {
            System.out.println("Deque is empty");
            return;
        }
        System.out.println("Deleted from rear: " + last.data);
        last = last.prev;
        if (last != null) {
            last.next = null;
        } else {
            first = null; // Deque is now empty
        }
    }

    // Display from front
    public void displayFromFront() {
        Node current = first;
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
        System.out.println();
    }

    // Display from rear
    public void displayFromRear() {
        Node current = last;
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.prev;
        }
        System.out.println();
    }
}

// Step 10: Another class Deque
class Deque {
    private DoubleLinkedList dll = new DoubleLinkedList();

    // Step 11: Declare the inserted operation
    public void insertAtFront(int data) {
        dll.insertFront(data);
        System.out.println("Inserted to Front");
    }

    public void insertAtRear(int data) {
        dll.insertRear(data);
        System.out.println("Inserted to Rear");
    }

    // Step 14: Declare the deletion operation
    public void deleteAtFront() {
        dll.deleteFront();
    }

    public void deleteAtRear() {
        dll.deleteRear();
    }

    public void displayFromFront() {
        dll.displayFromFront();
    }

    public void displayFromRear() {
        dll.displayFromRear();
    }
}

// Step 17: Declare the main class DequeApp
public class DequeApp {
    public static void main(String[] args) throws IOException {
        String ch = "y";
        BufferedReader inp = new BufferedReader(new InputStreamReader(System.in));
        Deque q = new Deque();

        while (ch.equals("y")) {
            System.out.println("1. Insert at Front");
            System.out.println("2. Insert at Rear");
            System.out.println("3. Delete at Front");
            System.out.println("4. Delete at Rear");
            System.out.println("5. Display From Front");
            System.out.println("6. Display From Rear");
            System.out.print("Enter your choice: ");
            int option = Integer.parseInt(inp.readLine());

            switch (option) {
                case 1:
                    System.out.print("Enter the data: ");
                    int data = Integer.parseInt(inp.readLine());
                    q.insertAtFront(data);
                    break;
                case 2:
                    System.out.print("Enter the data: ");
                    data = Integer.parseInt(inp.readLine());
                    q.insertAtRear(data);
                    break;
                case 3:
                    q.deleteAtFront ();
                    break;
                case 4:
                    q.deleteAtRear();
                    break;
                case 5:
                    q.displayFromFront();
                    break;
                case 6:
                    q.displayFromRear();
                    break;
                default:
                    System.out.println("Invalid option");
            }

            System.out.print("Do you want to continue (Type y or n)? ");
            ch = inp.readLine();
        }
    }
}