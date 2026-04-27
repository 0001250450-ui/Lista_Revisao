package Lista_Revisao;
import java.util.Scanner;

public class exercicio6 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Digite o primeiro número: ");
        double n1 = leitor.nextDouble();
        System.out.print("Digite a operação (+, -, *, /): ");
        char op = leitor.next().charAt(0);
        System.out.print("Digite o segundo número: ");
        double n2 = leitor.nextDouble();

        if (op == '+') System.out.println("Resultado: " + (n1 + n2));
        else if (op == '-') System.out.println("Resultado: " + (n1 - n2));
        else if (op == '*') System.out.println("Resultado: " + (n1 * n2));
        else if (op == '/') {
            if (n2 != 0) System.out.println("Resultado: " + (n1 / n2));
            else System.out.println("Erro: Divisão por zero.");
        }
        leitor.close();
    }
}