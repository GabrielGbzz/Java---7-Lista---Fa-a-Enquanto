package LISTAA_8;

import java.util.Scanner;

public class peso_de_carga {
    public static void main(String[] args) {
        Scanner sm = new Scanner(System.in);
        int soma = 0;
        int n;
        do {
            System.out.println("Digite o peso das caixas");
            n = sm.nextInt();
            soma+= n;

        }while (soma < 1001);
        System.out.println("O peso foi ultrapassado: " + soma );
        sm.close();
    }
}
