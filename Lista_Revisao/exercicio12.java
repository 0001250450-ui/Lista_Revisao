package Lista_Revisao;
import java.util.Scanner;

public class exercicio12 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Digite o valor do produto: ");
        double valor = leitor.nextDouble();
        System.out.print("Código de pagamento (1: À vista, 2: Cartão, 3: 2x): ");
        int codigo = leitor.nextInt();

        if (codigo == 1) {
            System.out.println("Valor com 10% de desconto: " + (valor * 0.90));
        } else if (codigo == 2) {
            System.out.println("Valor com 5% de desconto: " + (valor * 0.95));
        } else if (codigo == 3) {
            System.out.println("Valor normal (2x): " + valor);
        } else {
            System.out.println("Código inválido.");
        }
        leitor.close();
    }
}
