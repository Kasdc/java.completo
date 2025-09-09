package arrays;

import java.util.Scanner;

public class MatrizTeste {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite o 1 numero: ");
        int n1 = entrada.nextInt();

        System.out.println("Digite o 2 numero: ");
        int n2 = entrada.nextInt();

        int [][] matriz = new int[n1][n2];



        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.printf("[ %d ]", j + 1);
            }
            System.out.printf(" - (%d)\n", i + 1);
        }



        entrada.close();
    }
}
