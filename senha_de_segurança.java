package LISTAA_8;

import java.util.Scanner;

public class senha_de_segurança {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite sua senha");
        int x = sc.nextInt();
        do {
            if (x ==1234);
            System.out.println("Senha incorreta tente novamente");
            x = sc.nextInt();

        }while (x !=1234);
        System.out.println("Senha correta");
        sc.close();
    }
}
