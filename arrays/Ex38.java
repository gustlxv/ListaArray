package flamingo.aprendendo.arrays;

import java.util.Scanner;

public class Ex38 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] nomes = new String[4];
        for (int i = 0; i < nomes.length; i++) {
            System.out.println("Digite o valor " + (i + 1) + ":");
            nomes[i] = scanner.nextLine();
        }
        double[][] notas = new double[4][3];
        for (int i = 0; i < notas.length; i++) {
            for (int j = 0; j < notas[i].length; j++) {
                System.out.println("Digite o valor [" + i + "][" + j + "]:");
                notas[i][j] = scanner.nextDouble();
            }
        }
        for (int i = 0; i < nomes.length; i++) {
            double soma = 0;
            System.out.println("Aluno: " + nomes[i]);
            for (int j = 0; j < notas[i].length; j++) {
                System.out.println("Nota: " + notas[i][j]);
                soma += notas[i][j];
            }
            double media = soma / notas[i].length;
            System.out.println("Média: " + media);
            if (media >= 7) {
                System.out.println("Aprovado");
            } else {
                System.out.println("Reprovado");
            }
        }
    }
}
