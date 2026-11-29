package flamingo.aprendendo.arrays;

import java.util.Scanner;

public class Ex27 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] nomes = new String[6];
        for (int i = 0; i < nomes.length; i++) {
            System.out.println("Digite o valor " + (i + 1) + ":");
            nomes[i] = scanner.nextLine();
        }

        int contador = 0;
        for (int i = 0; i < nomes.length; i++) {
            if (nomes[i].length() > 0 && (nomes[i].charAt(0) == 'A' || nomes[i].charAt(0) == 'a')) {
                contador++;
            }
        }
        System.out.println("Quantidade: " + contador);
    }
}
