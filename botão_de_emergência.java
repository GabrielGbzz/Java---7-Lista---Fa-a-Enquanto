package LISTAA_8;

import java.sql.SQLOutput;
import java.util.Scanner;

public class botão_de_emergência {
    public static void main(String[] args) {
        System.out.println("Digite o status 0 para Ok e 1 para EMERGENCIA");
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        do {
            if (x==0);
            System.out.println("Operação normal");
            x = sc.nextInt();

        }while (x!=1);
        System.out.println("EMERGENCIA");
        sc.close();

    }
}
