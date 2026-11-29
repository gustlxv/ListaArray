package flamingo.aprendendo.arrays;

import java.util.Scanner;

public class Ex44 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[][] matriz = new int[3][3];
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.println("Digite o valor [" + i + "][" + j + "]:");
                matriz[i][j] = scanner.nextInt();
            }
        }

        System.out.println("Número para pesquisar:");
        int pesquisa = scanner.nextInt();
        boolean encontrado = false;
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] == pesquisa) {
                    System.out.println("Linha " + i + ", coluna " + j);
                    encontrado = true;
                }
            }
        }
        if (!encontrado) {
            System.out.println("Número não encontrado.");
        }
    }
}
