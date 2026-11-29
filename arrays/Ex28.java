package flamingo.aprendendo.arrays;

import java.util.Scanner;

public class Ex28 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] nomes = new String[5];
        for (int i = 0; i < nomes.length; i++) {
            System.out.println("Digite o valor " + (i + 1) + ":");
            nomes[i] = scanner.nextLine();
        }
        double[] notas = new double[5];
        for (int i = 0; i < notas.length; i++) {
            System.out.println("Digite o valor " + (i + 1) + ":");
            notas[i] = scanner.nextDouble();
        }
        for (int i = 0; i < nomes.length; i++) {
            System.out.println(nomes[i] + " - Nota: " + notas[i]);
            if (notas[i] >= 7) {
                System.out.println("Aprovado");
            } else {
                System.out.println("Reprovado");
            }
        }
    }
}
