package flamingo.aprendendo.arrays;

import java.util.Scanner;

public class Ex06 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] numeros = new int[6];
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Digite o valor " + (i + 1) + ":");
            numeros[i] = scanner.nextInt();
        }

        int menor = numeros[0];
        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] < menor) {
                menor = numeros[i];
            }
        }
        System.out.println("Menor: " + menor);
    }
}
