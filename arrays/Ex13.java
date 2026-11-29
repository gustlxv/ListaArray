package flamingo.aprendendo.arrays;

import java.util.Scanner;

public class Ex13 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] numeros = new int[10];
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Digite o valor " + (i + 1) + ":");
            numeros[i] = scanner.nextInt();
        }

        System.out.println("Número para pesquisar:");
        int pesquisa = scanner.nextInt();
        int contador = 0;
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] == pesquisa) {
                contador++;
            }
        }
        System.out.println("Repetições: " + contador);
    }
}
