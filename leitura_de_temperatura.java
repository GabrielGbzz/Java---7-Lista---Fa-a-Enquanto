package LISTAA_8;

import java.util.Scanner;

public class leitura_de_temperatura {
    public static void main(String[] args) {
        Scanner sm = new Scanner(System.in);
        int n;
        do {
            System.out.println("Digite a temperatura");
            n = sm.nextInt();

        }while (n < 180);
        System.out.println("Programa encerrado");
        System.out.println("A temperatura passou de 180 graus: " + n);
        sm.close();
    }
}
