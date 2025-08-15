class MultiplicationTableGenerator {
    private int size;
    
    public MultiplicationTableGenerator(int size) {
        this.size = size;
    }
    
    public int[][] generateTable() {
        int[][] table = new int[size][size];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                table[i][j] = (i + 1) * (j + 1);
            }
        }
        return table;
    }
    
    public int getSize() {
        return size;
    }
}

public class MultiplicationTablePrinter {
    private MultiplicationTableGenerator generator;
    
    public MultiplicationTablePrinter(MultiplicationTableGenerator generator) {
        this.generator = generator;
    }
    
    public void printTable() {
        int size = generator.getSize();
        int[][] table = generator.generateTable();
        
        System.out.println("\t\t\t     MULTIPLICATION TABLE\n");
        
        System.out.print("+-----+");
        for (int i = 0; i < size; i++) {
            System.out.print("-----+");
        }
        System.out.println();
        
        System.out.print("|     |");
        for (int j = 1; j <= size; j++) {
            System.out.printf(" %3d |", j);
        }
        System.out.println();
        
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
            
            System.out.print("+-----+");
            for (int j = 0; j < size; j++) {
                System.out.print("-----+");
            }
            System.out.println();
        }
    }
    
    public static void main(String[] args) {
        MultiplicationTableGenerator generator = new MultiplicationTableGenerator(12);
        MultiplicationTablePrinter printer = new MultiplicationTablePrinter(generator);
        printer.printTable();
    }
}