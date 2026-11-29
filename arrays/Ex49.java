package flamingo.aprendendo.arrays;

import java.util.Scanner;

public class Ex49 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double[][] vendas = new double[3][4];
        for (int i = 0; i < vendas.length; i++) {
            for (int j = 0; j < vendas[i].length; j++) {
                System.out.println("Digite o valor [" + i + "][" + j + "]:");
                vendas[i][j] = scanner.nextDouble();
            }
        }

        double maior = 0;
        int vendedor = 0;
        for (int i = 0; i < vendas.length; i++) {
            double total = 0;
            for (int j = 0; j < vendas[i].length; j++) {
                total += vendas[i][j];
            }
            System.out.println("Vendedor " + (i + 1) + ": R$ " + total);
            if (i == 0 || total > maior) {
                maior = total;
                vendedor = i;
            }
        }
        System.out.println("Vendedor que mais vendeu: " + (vendedor + 1));
    }
}
