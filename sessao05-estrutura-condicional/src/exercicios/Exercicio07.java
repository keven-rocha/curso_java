package exercicios;

import java.util.Locale;
import java.util.Scanner;

public class Exercicio07 {
    public static void main(String[] args) {
    /*Leia 2 valores com uma casa decimal (x e y), que devem representar as coordenadas
de um ponto em um plano. A seguir, determine qual o quadrante ao qual pertence o
ponto, ou se está sobre um dos eixos cartesianos ou na origem (x = y = 0).
Se o ponto estiver na origem, escreva a mensagem “Origem”.
Se o ponto estiver sobre um dos eixos escreva “Eixo X” ou “Eixo Y”, conforme for a
situação. */
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        double X, Y;

        System.out.print("Informe a coordenada X: ");
        X = sc.nextDouble();
        System.out.print("Informe a coordenada Y: ");
        Y = sc.nextDouble();

        if (X == 0 && Y == 0){
            System.out.println("Origem");
        }
        else if(X == 0){
            System.out.println("Eixo Y");
        }
        else if (Y == 0){
            System.out.println("Eixo X");
        }

        else if (X > 0 && Y > 0 ){
            System.out.println("Q1");
        }
        else if ( X < 0 && Y < 0){
            System.out.println("Q3");
        }
        else if (X < 0 && Y > 0){
            System.out.println("Q2");
        }
        else{
            System.out.println("Q4");
        }


        sc.close();
    }
    
}
