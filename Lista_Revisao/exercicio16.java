package Lista_Revisao;
import java.util.Scanner;

public class exercicio16 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.print("Digite um número para verificar a divisibilidade tripla: ");
        int numero = leitor.nextInt();

        if (numero % 2 == 0 && numero % 3 == 0 && numero % 5 == 0) {
            System.out.println("O número " + numero + " é divisível por 2, 3 e 5 ao mesmo tempo.");
        } else {
            System.out.println("O número " + numero + " NÃO é divisível por 2, 3 e 5 simultaneamente.");
        }

        leitor.close();
    }
}