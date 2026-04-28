package LISTAA_8;

import java.util.Scanner;

public class media_de_producao {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        int cont = 0;
        int soma = 0;
        do {
            System.out.println("Digite seu número");
            n = sc.nextInt();
            soma += n;
            cont++;

        }while (cont<5);
        System.out.println("A sua média é :" + (soma/cont));
        sc.close();

    }
}
