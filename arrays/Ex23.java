package flamingo.aprendendo.arrays;

import java.util.Scanner;

public class Ex23 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] numeros = new int[5];
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Digite o valor " + (i + 1) + ":");
            numeros[i] = scanner.nextInt();
        }

        System.out.println("Multiplicador:");
        int multiplicador = scanner.nextInt();
        for (int i = 0; i < numeros.length; i++) {
            System.out.println(numeros[i] * multiplicador);
        }
    }
}
