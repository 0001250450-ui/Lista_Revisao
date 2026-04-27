package Lista_Revisao;
import java.util.Scanner;

public class exercicio11 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int num = leitor.nextInt();

        if (num % 2 == 0 && num < 100) {
            System.out.println("O número é PAR e menor que 100.");
        } else if (num % 2 != 0 && num > 100) {
            System.out.println("O número é ÍMPAR e maior que 100.");
        } else {
            System.out.println("O número não atende às condições específicas.");
        }
        leitor.close();
    }
}