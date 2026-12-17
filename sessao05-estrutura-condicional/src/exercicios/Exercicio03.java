package exercicios;

import java.util.Locale;
import java.util.Scanner;

public class Exercicio03 {
    public static void main(String[] args) {
        /*Leia 2 valores inteiros (A e B). Após, o programa deve mostrar uma mensagem "Sao Multiplos" ou "Nao sao
Multiplos", indicando se os valores lidos são múltiplos entre si. Atenção: os números devem poder ser digitados em
ordem crescente ou decrescente. */
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int numA, numB;

        System.out.print("Informe o Primeiro Valor: ");
        numA = sc.nextInt();
        System.out.print("Informe o Segundo Valor: ");
        numB = sc.nextInt();

        if (numA % numB == 0 || numB % numA == 0) {
            System.out.println("SAO MULTIPLOS");
        }
        else {
            System.out.println("NAO SAO MULTIPLOS");
        }

        sc.close();
    }
    
}
