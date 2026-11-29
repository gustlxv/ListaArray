package flamingo.aprendendo.arrays;

import java.util.Scanner;

public class Ex12 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] numeros = new int[8];
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Digite o valor " + (i + 1) + ":");
            numeros[i] = scanner.nextInt();
        }

        System.out.println("Número para pesquisar:");
        int pesquisa = scanner.nextInt();
        boolean encontrado = false;
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] == pesquisa) {
                System.out.println("Encontrado no índice: " + i);
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("Número não encontrado.");
        }
    }
}
