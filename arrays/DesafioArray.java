package arrays;

import java.util.Arrays;
import java.util.Locale;
import java.util.Scanner;

public class DesafioArray {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in).useLocale(Locale.US);
        System.out.println("Quantas notas voce quer inserir: ");
        int qntdNotas = entrada.nextInt();
        double[] notaAluno = new double[qntdNotas];

        for (int i = 0; i < notaAluno.length; i++) {

            System.out.println("digite a nota: ");
            notaAluno[i] = entrada.nextDouble();
        }
        System.out.println(Arrays.toString(notaAluno));

        double total = 0;
        for(double nota: notaAluno){
            total += nota;
        }
        double media = total / notaAluno.length;

        System.out.printf("Quantidade de notas: %d \nSoma das notas: %f \nMedia das notas: %f"
                ,qntdNotas, total, media );
        
        




        entrada.close();



    }
}
