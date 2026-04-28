package LISTAA_8;

import java.util.Scanner;

public class relatorio_final {
        public static void main(String[] args) {
            Scanner sm = new Scanner(System.in);
            int t = 0;
            int boas = 0;
            int d = 0;
            do {
                t++;
                System.out.println("Peça " + t + ": Digite 'OK' ou 'Defeito'");
                String s = sm.next();
                if (s.equalsIgnoreCase("OK")) {
                    boas++;
                 } else if (s.equalsIgnoreCase("Defeito")) {
                    d++;
                  } else {
                    System.out.println("Entrada inválida,Considerando como defeito.");
                    d++;
                }

            } while (t < 50);
            double p = (d * 100.0) / t;
            System.out.println("\n--- RELATÓRIO FINAL ---");
            System.out.println("Total de peças: " + t);
            System.out.println("Peças boas: " + boas);
            System.out.println("Peças com defeito: " + d);
            System.out.printf("Porcentagem de perda: %.2f%%\n", p);
            sm.close();
        }
    }

