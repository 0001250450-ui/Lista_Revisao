package Lista_Revisao;
import java.util.Scanner;

public class exercicio5 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Digite um número: ");
        double num = leitor.nextDouble();

        if (num >= 100 && num <= 200) {
            System.out.println("O número está entre 100 e 200.");
        } else if (num < 100) {
            System.out.println("O número é menor que o intervalo.");
        } else {
            System.out.println("O número é maior que o intervalo.");
        }
        leitor.close();
    }
}