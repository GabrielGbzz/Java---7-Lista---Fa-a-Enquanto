package LISTAA_8;

import java.util.Scanner;

public class consumo_energetico {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int soma = 0;
        do {
            System.out.println("Digite o número");
            int num = sc.nextInt();
            soma+=num;
        }while(soma<500);
        System.out.println("Programa encerrado, o numero de kWh foi de :" + soma);
        sc.close();

    }
}
