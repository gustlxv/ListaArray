package flamingo.aprendendo.arrays;

import java.util.Scanner;

public class Ex02 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] idades = new int[6];
        for (int i = 0; i < idades.length; i++) {
            System.out.println("Digite o valor " + (i + 1) + ":");
            idades[i] = scanner.nextInt();
        }

        for (int i = 0; i < idades.length; i++) {
            System.out.println(idades[i]);
        }
    }
}
