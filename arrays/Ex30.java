package flamingo.aprendendo.arrays;

import java.util.Scanner;

public class Ex30 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] produtos = new String[5];
        for (int i = 0; i < produtos.length; i++) {
            System.out.println("Digite o valor " + (i + 1) + ":");
            produtos[i] = scanner.nextLine();
        }
        int[] quantidades = new int[5];
        for (int i = 0; i < quantidades.length; i++) {
            System.out.println("Digite o valor " + (i + 1) + ":");
            quantidades[i] = scanner.nextInt();
        }
        for (int i = 0; i < produtos.length; i++) {
            if (quantidades[i] < 5) {
                System.out.println(produtos[i] + ": " + quantidades[i]);
            }
        }
    }
}
