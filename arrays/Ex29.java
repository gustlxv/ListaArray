package flamingo.aprendendo.arrays;

import java.util.Scanner;

public class Ex29 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] produtos = new String[5];
        for (int i = 0; i < produtos.length; i++) {
            System.out.println("Digite o valor " + (i + 1) + ":");
            produtos[i] = scanner.nextLine();
        }

        System.out.println("1 - Listar produtos");
        System.out.println("2 - Buscar produto");
        System.out.println("3 - Quantidade de produtos");
        int opcao = scanner.nextInt();
        scanner.nextLine();
        switch (opcao) {
            case 1:
                for (int i = 0; i < produtos.length; i++) {
                    System.out.println(produtos[i]);
                }
                break;
            case 2:
                System.out.println("Nome do produto:");
                String pesquisa = scanner.nextLine();
                boolean encontrado = false;
                for (int i = 0; i < produtos.length; i++) {
                    if (pesquisa.equals(produtos[i])) {
                        encontrado = true;
                    }
                }
                if (encontrado) {
                    System.out.println("Produto encontrado.");
                } else {
                    System.out.println("Produto não encontrado.");
                }
                break;
            case 3:
                System.out.println(produtos.length);
                break;
            default:
                System.out.println("Opção inválida.");
        }
    }
}
