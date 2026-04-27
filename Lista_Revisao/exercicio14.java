package Lista_Revisao;
import java.util.Scanner;
public class exercicio14 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Digite o salário: ");
        double salario = leitor.nextDouble();

        if (salario <= 2000) {
            System.out.println("Isento de imposto.");
        } else if (salario <= 5000) {
            System.out.println("Imposto de 10%: R$ " + (salario * 0.10));
        } else {
            System.out.println("Imposto de 20%: R$ " + (salario * 0.20));
        }
        leitor.close();
    }
}
