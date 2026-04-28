package LISTAA_8;

import java.util.Scanner;

public class umidade_do_ar {
    public static void main(String[] args) {
        Scanner sm = new Scanner(System.in);
        int n = 0;
        do {
            if (n < 40 || n > 60) {


                System.out.println("Digite a umidade");
                n = sm.nextInt();
            }


        }while (n <40 || n > 60);
        System.out.println("programa encerrado");
        sm.close();

    }
}
