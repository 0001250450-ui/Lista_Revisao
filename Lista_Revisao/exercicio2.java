package Lista_Revisao;
import java.util.Scanner;
public class exercicio2 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.println("Digite os três lados:");
        double a = leitor.nextDouble();
        double b = leitor.nextDouble();
        double c = leitor.nextDouble();

        if (a < b + c && b < a + c && c < a + b) {
            System.out.println("Podem formar um triângulo.");
        } else {
            System.out.println("Não podem formar um triângulo.");
        }
        leitor.close();
    }
}
