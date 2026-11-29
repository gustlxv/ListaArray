package flamingo.aprendendo.arrays;

import java.util.Scanner;

public class Ex18 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double[] notas = new double[6];
        for (int i = 0; i < notas.length; i++) {
            System.out.println("Digite o valor " + (i + 1) + ":");
            notas[i] = scanner.nextDouble();
        }

        double maior = notas[0];
        double menor = notas[0];
        double soma = 0;
        for (int i = 0; i < notas.length; i++) {
            soma += notas[i];
            if (notas[i] > maior) {
                maior = notas[i];
            }
            if (notas[i] < menor) {
                menor = notas[i];
            }
        }
        System.out.println("Maior: " + maior);
        System.out.println("Menor: " + menor);
        System.out.println("Média: " + soma / notas.length);
    }
}
