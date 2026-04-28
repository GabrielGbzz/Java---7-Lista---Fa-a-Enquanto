package LISTAA_8;

import java.util.Scanner;

public class calculo_de_eficiencia_oee {
    public static void main(String[] args) {
        Scanner sm = new Scanner(System.in);
        double disp;
        double Tt ;
        double tp ;
        double cont = 0;
        do {
           System.out.println("Digite o tempo de produção");
            tp = sm.nextInt();
            System.out.println("Digite o tempo total de uso");
            Tt = sm.nextInt();
            disp = (tp / Tt);
            cont++;
            System.out.println("A disponibilidade da maquina foi de : " + disp * 100 + "%");

        }while (cont<3);
        System.out.println("programa encerrado");
        sm.close();
    }
}
