package LISTAA_8;

import java.util.Scanner;

public class alerta_de_manutencao_preventiva {
    public static void main(String[] args) {
        Scanner sm = new Scanner(System.in);
        int x;
        System.out.println("Digite");
        do {

            x = sm.nextInt();
            if (x < 1 || x > 31){
                System.out.println("Digite novamente");
            }

        }while (x < 1 || x > 31 );
        System.out.println("Programa encerrado");
        sm.close();
    }
}
