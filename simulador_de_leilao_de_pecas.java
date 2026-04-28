package LISTAA_8;

import java.util.Scanner;

public class simulador_de_leilao_de_pecas {
    public static void main(String[] args) {
        Scanner sm = new Scanner(System.in);
        int n;
        System.out.println("Digite o lance");
        do {

            n = sm.nextInt();
            if (n < 50){
                System.out.println("Digite novamente");
            }

        }while (n != 0);
        System.out.println("Programa encerrado");
        System.out.println("O lance foi acima de 50");
        sm.close();
    }
}
