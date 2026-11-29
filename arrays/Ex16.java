package flamingo.aprendendo.arrays;

import java.util.Scanner;

public class Ex16 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] numeros = new int[5];
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Digite o valor " + (i + 1) + ":");
            numeros[i] = scanner.nextInt();
        }

        int[] dobros = new int[5];
        for (int i = 0; i < numeros.length; i++) {
            dobros[i] = numeros[i] * 2;
        }
        for (int i = 0; i < dobros.length; i++) {
            System.out.println(dobros[i]);
        }
    }
}
