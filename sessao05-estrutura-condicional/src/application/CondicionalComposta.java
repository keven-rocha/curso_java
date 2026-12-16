package application;
import java.util.Locale;
import java.util.Scanner;

public class CondicionalComposta {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int horas;

        System.out.println("Que horas são ?");
        horas = sc.nextInt();

        if (horas < 12){
            System.out.println("Bom Dia");
        }
        else{
            System.out.println("Boa Tarde");
        }
        sc.close();
    }
}
