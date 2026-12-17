package exercicios;

import java.util.Locale;
import java.util.Scanner;

public class Exercicio05 {
    public static void main(String[] args) {
        /*Com base na tabela abaixo, escreva um programa que leia o código de um item e a quantidade deste item. A
seguir, calcule e mostre o valor da conta a pagar. */
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int codigo;
        int qtd;
       
        
        double cachorroQuente = 4.0;
        double xSalada = 4.50;
        double xBacon = 5.0;
        double torradaSimples = 2.0;
        double refrigerante = 1.50;
        
        double total = 0.0;

        codigo = sc.nextInt();
        qtd = sc.nextInt();

        if (codigo == 1){
            total = qtd * cachorroQuente;
        }
        else if (codigo == 2){
            total = qtd * xSalada;
        }
        else if (codigo == 3){
            total = qtd * xBacon;
        }
        else if (codigo == 4) {
            total = qtd * torradaSimples;
        }
        else if (codigo == 5){
            total = qtd * refrigerante;
        }
        else {
            System.out.println("CODIGO NAO CONSTA NA TABELA");
        }

        if (codigo >=1 && codigo <= 5){
            System.out.printf("TOTAL : R$%.2f ", total);

        }


        sc.close();

    }
}
