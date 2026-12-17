package exercicios;

import java.util.Locale;
import java.util.Scanner;

public class Exercicio04 {
    public static void main(String[] args) {
        /*Leia a hora inicial e a hora final de um jogo. A seguir calcule a duração do jogo, sabendo que o mesmo pode
começar em um dia e terminar em outro, tendo uma duração mínima de 1 hora e máxima de 24 horas */
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int horaInicial, horaFinal, horas;

        System.out.println("Informe a Hora Inicial: ");
        horaInicial = sc.nextInt();
        System.out.println("Informe a Hora Final");
        horaFinal = sc.nextInt();

        if ( horaInicial < horaFinal){
            horas = horaFinal - horaInicial;
        }
        else {
            horas = 24 - horaInicial + horaFinal;
        }

        System.out.println();
        System.out.println("O JOGO DUROU " + horas + " HORAS(S)");



        sc.close();
    }
}
