package flamingo.aprendendo.arrays;

import java.util.Scanner;

public class Ex47 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[][] matriz = new int[3][3];
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.println("Digite o valor [" + i + "][" + j + "]:");
                matriz[i][j] = scanner.nextInt();
            }
        }

        System.out.println("Multiplicador:");
        int multiplicador = scanner.nextInt();
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] * multiplicador + " ");
            }
            System.out.println();
        }
    }
}
