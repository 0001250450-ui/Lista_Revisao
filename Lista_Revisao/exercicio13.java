package Lista_Revisao;
import java.util.Scanner;

public class exercicio13 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Digite um número de 4 dígitos: ");
        int num = leitor.nextInt();

        int parte1 = num / 100; // Pega os dois primeiros
        int parte2 = num % 100; // Pega os dois últimos
        int soma = parte1 + parte2;

        if (Math.pow(soma, 2) == num) {
            System.out.println(num + " é um NÚMERO MÁGICO.");
        } else {
            System.out.println(num + " não é um número mágico.");
        }
        leitor.close();
    }
}