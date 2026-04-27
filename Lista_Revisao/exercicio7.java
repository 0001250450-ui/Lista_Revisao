package Lista_Revisao;
import java.util.Scanner;

public class exercicio7 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int num = leitor.nextInt();

        if (num % 7 == 0 || num % 11 == 0) {
            System.out.println("É múltiplo de 7 ou 11.");
        } else {
            System.out.println("Não é múltiplo de 7 nem de 11.");
        }
        leitor.close();
    }
}