package flamingo.aprendendo.arrays;

import java.util.Scanner;

public class Ex08 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] numeros = new int[10];
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Digite o valor " + (i + 1) + ":");
            numeros[i] = scanner.nextInt();
        }

        int contador = 0;
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] % 2 != 0) {
                contador++;
            }
        }
        System.out.println("Ímpares: " + contador);
    }
}
