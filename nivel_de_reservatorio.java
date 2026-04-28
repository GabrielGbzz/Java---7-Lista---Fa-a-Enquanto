package LISTAA_8;

import java.util.Scanner;

public class nivel_de_reservatorio {
    public static void main(String[] args) {
        Scanner sm = new Scanner(System.in);
        int n;
        do {
            System.out.println("Digite o nivel do tanque de oleo");
            n = sm.nextInt();
            if (n < 80){
                System.out.println("Enchendo");
            }

        }while (n < 80);
        System.out.println("Encerrado, ultrapassou 80%");
        sm.close();
    }
}
