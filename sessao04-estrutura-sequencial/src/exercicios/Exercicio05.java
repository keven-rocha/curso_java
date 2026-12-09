package exercicios;

import java.util.Locale;
import java.util.Scanner;

public class Exercicio05 {
    public static void main(String[] args) {
/*Fazer um programa para ler o código de uma peça 1, o número de peças 1, o valor unitário de cada 
peça 1, o código de uma peça 2, o número de peças 2 e o valor unitário de cada peça 2. 
Calcule e mostre o valor a ser pago */

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int codPeca1, codPeca2;
        int qtdPeca1, qtdPeca2;
        double vlrUnitario1, vlrUnitario2, valorTotal;

        codPeca1 = sc.nextInt();
        qtdPeca1 = sc.nextInt();
        vlrUnitario1 = sc.nextDouble();
        
        codPeca2 = sc.nextInt();
        qtdPeca2 = sc.nextInt();
        vlrUnitario2 = sc.nextDouble();

        valorTotal = (vlrUnitario1 * qtdPeca1) + (vlrUnitario2 * qtdPeca2);

        System.out.printf("VALOR A PAGAR: R$ %.2f", valorTotal);




        sc.close();
    }
}
