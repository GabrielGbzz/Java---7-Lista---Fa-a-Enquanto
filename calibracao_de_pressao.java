package LISTAA_8;

import java.util.Scanner;

public class calibracao_de_pressao {
    public static void main(String[] args) {
        Scanner sm = new Scanner(System.in);
        int n;
        int bar;

        do {
            System.out.println("Digite a pressão da caldeira");
            n = sm.nextInt();
            bar = n * 100000;
            if (bar <  1000000) {
                System.out.println("Digite a pressão novamente");
                n = sm.nextInt();
                bar = n * 100000;

            }
        }  while (bar <1000000) ;
        System.out.println("A pressão atingiu o nivel ideal.");
        sm.close();
    }
}
