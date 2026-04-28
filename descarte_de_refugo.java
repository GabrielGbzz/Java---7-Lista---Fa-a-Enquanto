package LISTAA_8;

import java.util.Scanner;

public class descarte_de_refugo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cont = 0;
        do {
            System.out.println("Digite se a peça está 'OK' ou 'Defeito'");
            String s = sc.next();
            if (s.equals("Defeito")){
                cont++;
            }
        }while (cont < 6);
        System.out.println("Programa encerrado, a produção teve mais de 5 defeitos");
        sc.close();
    }
}
