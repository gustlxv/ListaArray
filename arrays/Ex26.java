package flamingo.aprendendo.arrays;

import java.util.Scanner;

public class Ex26 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] nomes = new String[6];
        for (int i = 0; i < nomes.length; i++) {
            System.out.println("Digite o valor " + (i + 1) + ":");
            nomes[i] = scanner.nextLine();
        }

        for (int i = 0; i < nomes.length; i++) {
            if (nomes[i].length() > 5) {
                System.out.println(nomes[i]);
            }
        }
    }
}
