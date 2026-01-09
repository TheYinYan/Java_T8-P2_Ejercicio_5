public class App {
    public static void main(String[] args) throws Exception {
        int[][] num = new int[6][10];
        int numMax = Integer.MIN_VALUE;
        int numMin = Integer.MAX_VALUE;
        int filaMax = 0;
        int filaMin = 0;
        int colMax = 0;
        int colMin = 0;

        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 10; j++) {
                num[i][j] = (int) (Math.random() * 1001);
                if (num[i][j] > numMax) {
                    numMax = num[i][j];
                    filaMax = i;
                    colMax = j;
                } else if (num[i][j] < numMin) {
                    numMin = num[i][j];
                    filaMin = i;
                    colMin = j;
                }

            }
        }
        for (int i = -1; i < 6; i++) {
            for (int j = -1; j < 10; j++) {
                if (i == -1 && j == -1) {
                    System.out.printf("%5s", " ");
                }
                if (i == -1 && j >= 0) {
                    System.out.printf("%5d", j);
                }
                if (i>=0 && j==-1) {
                    System.out.printf("%5d",i);
                }
                if (i >= 0 && j >= 0) {
                    System.out.printf("%5d", num[i][j]);
                }
            }
            System.out.println();
        }
        System.out.println();
        System.out.printf("El maximo es %d y esta en la fila %d, columna %d.%n", numMax, filaMax, colMax);
        System.out.printf("El minimo es %d y esta en la fila %d, columna %d.%n", numMin, filaMin, colMin);

    }
}
