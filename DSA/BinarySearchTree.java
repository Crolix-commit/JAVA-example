import java.util.Scanner;

// Step 2: Declare a class BSTNode
class BSTNode {
    // Step 3: Declare the variables
    int data;
    BSTNode left, right;

    // Step 4: Declare constructors
    BSTNode(int item) {
        data = item;
        left = right = null;
    }
}

// Step 12: Declare another class BST
class BST {
    BSTNode root;

    // Step 13: Declare the constructor
    BST() {
        root = null;
    }

    // Step 14: Function to check if tree is empty
    boolean isEmpty() {
        return root == null;
    }

    // Step 15: Function to insert data
    void insert(int data) {
        root = insertRec(root, data);
    }

    // Step 16: Function to insert data recursively
    BSTNode insertRec(BSTNode root, int data) {
        if (root == null) {
            root = new BSTNode(data);
            return root;
        }
        if (data < root.data)
            root.left = insertRec(root.left, data);
        else if (data > root.data)
            root.right = insertRec(root.right, data);
        return root;
    }

    // Step 17: Function to delete data
    void delete(int data) {
        root = deleteRec(root, data);
    }

    // Step 18: Function to count number of nodes
    int countNodes() {
        return countNodesRec(root);
    }

    // Step 19: Function to count number of nodes recursively
    int countNodesRec(BSTNode node) {
        if (node == null)
            return 0;
        return 1 + countNodesRec(node.left) + countNodesRec(node.right);
    }

    // Step 20: Function to search for an element
    boolean search(int data) {
        return searchRec(root, data);
    }

    // Step 21: Function to search for an element recursively
    boolean searchRec(BSTNode root, int data) {
        if (root == null)
            return false;
        if (data < root.data)
            return searchRec(root.left, data);
        else if (data > root.data)
            return searchRec(root.right, data);
        return true;
    }

    // Step 17: Function to delete data recursively
    BSTNode deleteRec(BSTNode root, int data) {
        if (root == null) return root;

        if (data < root.data)
            root.left = deleteRec(root.left, data);
        else if (data > root.data)
            root.right = deleteRec(root.right, data);
        else {
            // node with only one child or no child
            if (root.left == null)
                return root.right;
            else if (root.right == null)
                return root.left;

            // node with two children: get the inorder successor (smallest in the right subtree)
            root.data = minValue(root.right);
            root.right = deleteRec(root.right, root.data);
        }
        return root;
    }

    // Function to get the minimum value
    int minValue(BSTNode root) {
        int minValue = root.data;
        while (root.left != null) {
            minValue = root.left.data;
            root = root.left;
        }
        return minValue;
    }

    // Functions for traversals
    void inorder() {
        inorderRec(root);
    }

    void inorderRec(BSTNode root) {
        if (root != null) {
            inorderRec(root.left);
            System.out.print(root.data + " ");
            inorderRec(root.right);
        }
    }

    void preorder() {
        preorderRec(root);
    }

    void preorderRec(BSTNode root) {
        if (root != null) {
            System.out.print(root.data + " ");
            preorderRec(root.left);
            preorderRec(root.right);
        }
    }

    void postorder() {
        postorderRec(root);
    }

    void postorderRec(BSTNode root) {
        if (root != null) {
            postorderRec(root.left);
            postorderRec(root.right);
            System.out.print(root.data + " ");
        }
    }
}

// Step 25: Declare a main class BinarySearchTree
public class BinarySearchTree {
    public static void main(String[] args) {
        @SuppressWarnings("resource")
        Scanner scanner = new Scanner(System.in);
        BST bst = new BST();
        char choice;

        do {
            // Step 28: Perform tree operations
            System.out.println("Binary Search Tree Operations");
            System.out.println("1. Insert");
            System.out.println("2. Delete");
            System.out.println("3. Search");
            System.out.println("4. Count nodes");
            System.out.println("5. Check empty");
            System.out.print("Enter your choice (1-5): ");
            int option = scanner.nextInt();

            switch (option) {
                case 1:
                    System.out.print("Enter integer element to insert: ");
                    int data = scanner.nextInt();
                    bst.insert(data);
                    break;
                case 2:
                    System.out.print("Enter integer element to delete: ");
                    data = scanner.nextInt();
                    bst.delete(data);
                    break;
                case 3:
                    System.out.print("Enter integer element to search: ");
                    data = scanner.nextInt();
                    System.out.println("Search result: " + bst.search(data));
                    break;
                case 4:
                    System.out.println("Nodes = " + bst.countNodes());
                    break;
                case 5:
                    System.out.println("Empty status = " + bst.isEmpty());
                    break;
                default:
                    System.out.println("Invalid option");
            }

            // Step 29: After display tree
            System.out.println("Post order: ");
            bst.postorder();
            System.out.println("\nPre order: ");
            bst.preorder();
            System.out.println("\nIn order: ");
            bst.inorder();
            System.out.println("\nDo you want to continue (Type y or n)? ");
            choice = scanner.next().charAt(0);
        } while (choice == 'y' || choice == 'Y');
    }
}