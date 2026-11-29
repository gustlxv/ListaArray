package flamingo.aprendendo.arrays;

import java.util.Scanner;

public class Ex11 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] nomes = new String[5];
        for (int i = 0; i < nomes.length; i++) {
            System.out.println("Digite o valor " + (i + 1) + ":");
            nomes[i] = scanner.nextLine();
        }

        System.out.println("Nome para pesquisar:");
        String nomePesquisado = scanner.nextLine();
        boolean encontrado = false;
        for (int i = 0; i < nomes.length; i++) {
            if (nomePesquisado.equals(nomes[i])) {
                encontrado = true;
            }
        }
        if (encontrado) {
            System.out.println("Nome encontrado.");
        } else {
            System.out.println("Nome não encontrado.");
        }
    }
}
