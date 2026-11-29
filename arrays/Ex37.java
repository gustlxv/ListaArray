package flamingo.aprendendo.arrays;

import java.util.Scanner;

public class Ex37 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double[][] notas = new double[4][3];
        for (int i = 0; i < notas.length; i++) {
            for (int j = 0; j < notas[i].length; j++) {
                System.out.println("Digite o valor [" + i + "][" + j + "]:");
                notas[i][j] = scanner.nextDouble();
            }
        }

        for (int i = 0; i < notas.length; i++) {
            double soma = 0;
            for (int j = 0; j < notas[i].length; j++) {
                soma += notas[i][j];
            }
            System.out.println("Aluno " + (i + 1) + ": " + soma / notas[i].length);
        }
    }
}
