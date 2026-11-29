package flamingo.aprendendo.arrays;

import java.util.Scanner;

public class Ex22 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] array1 = new int[5];
        for (int i = 0; i < array1.length; i++) {
            System.out.println("Digite o valor " + (i + 1) + ":");
            array1[i] = scanner.nextInt();
        }
        int[] array2 = new int[5];
        for (int i = 0; i < array2.length; i++) {
            System.out.println("Digite o valor " + (i + 1) + ":");
            array2[i] = scanner.nextInt();
        }
        boolean iguais = true;
        for (int i = 0; i < array1.length; i++) {
            if (array1[i] != array2[i]) {
                iguais = false;
            }
        }
        if (iguais) {
            System.out.println("Arrays iguais.");
        } else {
            System.out.println("Arrays diferentes.");
        }
    }
}
