package LISTAA_8;

import java.util.Scanner;

public class horas_de_voo {

    public static void main(String[] args) {
        Scanner sm = new Scanner(System.in);
        int soma = 0;
        int n;
        do {
            System.out.println("Digite as horas de voo");
            n = sm.nextInt();
            soma+= n;

        }while (soma < 20);
        System.out.println("ultrpassou 20 h de voo: " + soma );
        sm.close();
    }
}

