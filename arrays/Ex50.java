package flamingo.aprendendo.arrays;

import java.util.Scanner;

public class Ex50 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[][] estoque = new int[3][5];
        for (int i = 0; i < estoque.length; i++) {
            for (int j = 0; j < estoque[i].length; j++) {
                System.out.println("Digite o valor [" + i + "][" + j + "]:");
                estoque[i][j] = scanner.nextInt();
            }
        }

        int maior = 0;
        int loja = 0;
        for (int i = 0; i < estoque.length; i++) {
            int total = 0;
            for (int j = 0; j < estoque[i].length; j++) {
                total += estoque[i][j];
            }
            System.out.println("Loja " + (i + 1) + ": " + total);
            if (i == 0 || total > maior) {
                maior = total;
                loja = i;
            }
        }
        for (int j = 0; j < estoque[0].length; j++) {
            int total = 0;
            for (int i = 0; i < estoque.length; i++) {
                total += estoque[i][j];
            }
            System.out.println("Produto " + (j + 1) + ": " + total);
        }
        System.out.println("Loja com maior estoque: " + (loja + 1));
    }
}
