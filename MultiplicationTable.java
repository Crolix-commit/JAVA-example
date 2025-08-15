public class MultiplicationTable {
    public static void main(String[] args) {
        int size = 12;
        int[][] table = new int[size][size];

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                table[i][j] = (i + 1) * (j + 1);  
            }
        }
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
}
