public class MultiplicationTable {
    private int size;
    private int[][] table;
    
    // Constructor
    public MultiplicationTable(int size) {
        this.size = size;
        generateTable();
    }
    
    // Method to generate multiplication table
    private void generateTable() {
        table = new int[size][size];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                table[i][j] = (i + 1) * (j + 1);
            }
        }
    }
    
    // Method to print multiplication table
    public void printTable() {
        System.out.println("\t\t\t     MULTIPLICATION TABLE\n");
        
        // Print column headers
        System.out.print("+-----+");
        for (int i = 0; i < size; i++) {
            System.out.print("-----+");
        }
        System.out.println();
        
        // Print column numbers
        System.out.print("|     |");
        for (int j = 1; j <= size; j++) {
            System.out.printf(" %3d |", j);
        }
        System.out.println();
        
        // Print table rows
        System.out.print("+-----+");
        for (int i = 0; i < size; i++) {
            System.out.print("-----+");
        }
        System.out.println();
        
        for (int i = 0; i < size; i++) {
            System.out.printf("| %3d |", (i + 1));
            for (int j = 0; j < size; j++) {
                System.out.printf(" %3d |", table[i][j]);
            }
            System.out.println();
            
            // Print row separator
            System.out.print("+-----+");
            for (int j = 0; j < size; j++) {
                System.out.print("-----+");
            }
            System.out.println();
        }
    }
    
    // Main method to run the program
    public static void main(String[] args) {
        MultiplicationTable multiplicationTable = new MultiplicationTable(12);
        multiplicationTable.printTable();
    }
}