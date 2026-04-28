package LISTAA_8;

public class controle_de_rotacao {
    public static void main(String[] args) {
        int soma = 0;
        do {
            soma+= 500;

            System.out.println(soma);
        }while (soma < 3000);
        System.out.println("Programa encerrado");
        System.out.println("o RPM ultrapassou 3000");
    }
}