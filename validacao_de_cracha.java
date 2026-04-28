package LISTAA_8;

import java.util.Scanner;

public class validacao_de_cracha {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            String cracha;

            do {
                System.out.print("Digite o código do crachá: ");
                cracha = sc.nextLine();

                if (!cracha.startsWith("SENAI-")) {
                    System.out.println("Crachá inválido! Deve começar com 'SENAI-'. Tente novamente.");
                }

            } while (!cracha.startsWith("SENAI-"));

            System.out.println("Crachá válido: " + cracha);

            sc.close();
        }
    }


