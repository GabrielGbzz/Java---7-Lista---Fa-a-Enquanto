package LISTAA_8;

import java.util.Scanner;

public class login_de_operador {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o nome de usuario");
        String x = sc.next();
        do {
            if (x!="ADMIN");
            System.out.println("Digite o usuario novamente");
            x = sc.next();
        }while (x=="ADMIN");
        System.out.println("Usuario correto");
        sc.close();
    }
}
