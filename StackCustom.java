// Step 1: Start
public class StackCustom {
    // Step 2: Declare the class StackCustom

    private int maxSize; // Maximum size of the stack
    private int top; // Index of the top element
    private Object[] stackArray; // Array to hold stack elements

    // Constructor to initialize the stack
    public StackCustom(int size) {
        // Step 3: Declare variables
        this.maxSize = size; // Set maximum size of the stack
        this.stackArray = new Object[maxSize]; // Initialize the stack array
        this.top = -1; // Stack is initially empty
    }

    // Step 4: Declare Methods
    
    // Push element to the top of the stack
    public void push(Object element) {
        if (isFull()) {
            System.out.println("Stack Overflow");
            return;
        }
        stackArray[++top] = element; // Increment top and add element
    }

    // Remove element from the top of the stack
    public Object pop() {
        if (isEmpty()) {
            System.out.println("Stack Underflow");
            return null;
        }
        return stackArray[top--]; // Return the top element and decrement top
    }

    // Check if stack is empty
    public boolean isEmpty() {
        return top == -1;
    }

    // Check if stack is full
    public boolean isFull() {
        return top == maxSize - 1;
    }

    // Return top element without removing it
    public Object peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return null;
        }
        return stackArray[top]; // Return the top element
    }

    // Main method to test the stack
    public static void main(String[] args) {
        // Step 11: Stop
        StackCustom stack = new StackCustom(5); // Create a stack with a maximum size of 5

        stack.push("Element 1");
        stack.push("Element 2");
        stack.push("Element 3");

        System.out.println("Top element is: " + stack.peek()); // Should print "Element 3"

        System.out.println("Popped element is: " + stack.pop()); // Should print "Element 3"
        System.out.println("Popped element is: " + stack.pop()); // Should print "Element 2"

        System.out.println("Stack is empty: " + stack.isEmpty()); // Should print false

        stack.push("Element 4");
        stack.push("Element 5");
        stack.push("Element 6"); // Stack should be full now

        System.out.println("Stack is full: " + stack.isFull()); // Should print true

        stack.push("Element 7"); // Should print "Stack Overflow"
    }
}