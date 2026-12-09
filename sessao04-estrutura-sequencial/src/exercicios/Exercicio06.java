package exercicios;

import java.util.Locale;
import java.util.Scanner;

public class Exercicio06 {
    public static void main(String[] args) {

/*Fazer um programa que leia três valores com ponto flutuante de dupla precisão: A, B e C. Em seguida, calcule e
mostre:
a) a área do triângulo retângulo que tem A por base e C por altura.
b) a área do círculo de raio C. (pi = 3.14159)
c) a área do trapézio que tem A e B por bases e C por altura.
d) a área do quadrado que tem lado B.
e) a área do retângulo que tem lados A e B */
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        double A, B, C;
        double pi = 3.14159;
        double triangulo, circulo, trapezio, quadrado, retangulo;
        
        A = sc.nextDouble();
        B = sc.nextDouble();
        C = sc.nextDouble();


    //a) a área do triângulo retângulo que tem A por base e C por altura.
        triangulo = (A*C)/2;
    //b) a área do círculo de raio C. (pi = 3.14159)
        circulo = pi * Math.pow(C, 2.0);
    //c) a área do trapézio que tem A e B por bases e C por altura. A = ((B + b) · h) / 2
        trapezio = ((A + B) * C) / 2;
    //d) a área do quadrado que tem lado B.
        quadrado = Math.pow(B, 2.0);
    //e) a área do retângulo que tem lados A e B
        retangulo = A * B;
    
    
        System.out.printf("TRIANGULO: %.3f\n", triangulo);
        System.out.printf("CIRCULO: %.3f\n", circulo);
        System.out.printf("TRAPEZIO: %.3f\n", trapezio);
        System.out.printf("QUADRADO: %.3f\n", quadrado);
        System.out.printf("RETANGULO: %.3f\n", retangulo);




        sc.close();
    }
}
