package exercicios;

import java.util.Locale;
import java.util.Scanner;

public class Exercicio08 {
    public static void main(String[] args) {
/* Em um país imaginário denominado Lisarb, todos os habitantes ficam felizes em pagar seus impostos, pois sabem
que nele não existem políticos corruptos e os recursos arrecadados são utilizados em benefício da população, sem
qualquer desvio. A moeda deste país é o Rombus, cujo símbolo é o R$.
Leia um valor com duas casas decimais, equivalente ao salário de uma pessoa de Lisarb. Em seguida, calcule e
mostre o valor que esta pessoa deve pagar de Imposto de Renda, segundo a tabela abaixo. */
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        double salario, ir8, ir18,ir28, total;

        System.out.print("Informe o Valor da Renda: ");
        salario = sc.nextDouble();

        if ( salario > 4500.00){
            ir28 = (salario - 4500) * 0.28;
            ir18 = (4500 - 3000) * 0.18;
            ir8 = (3000 - 2000) * 0.08;
            total = ir28 + ir18 + ir8;
            
            System.out.printf("R$%.2f\n", total);
        }
        else if (salario > 3000 && salario <= 4500){
            ir18 = (salario - 3000) * 0.18;
            ir8 = (3000 - 2000) * 0.08;
            
            total = ir18 + ir8;
            System.out.printf("R$%.2f\n", total);
        }
        else if(salario > 2000 && salario <= 3000){
            ir8 = (salario - 2000) * 0.08;
            
            System.out.printf("R$%.2f\n", ir8);
        }
        else{
            System.out.println("Isento");

        }

        sc.close();
    }
}
