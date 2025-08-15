public class Arraymerger {
    public void ArrayMerge(int[] array1, int[] array2) {
        int[] array3 = new int[100];
        int size = 0;
        for (int j = 0; j < array1.length; j++) {
            array3[size++] = array1[j];
        }
        for (int z = 0; z < array2.length; z++) {
            array3[size++] = array2[z];
        }
        for (int i = 0; i < size; i++) {
            if (i < array1.length) {
                System.out.printf("\n\t\t\tFirstArrayElement[%d]\t\t: %d", i, array3[i]);
            } else {
                System.out.printf("\n\t\t\tSecondArrayElement[%d]\t\t: %d", i, array3[i]);
            }
        }
    }
}