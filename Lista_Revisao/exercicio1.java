package Lista_Revisao;
import java.util.Scanner;

public class exercicio1 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.println("Digite três números:");
        double n1 = leitor.nextDouble();
        double n2 = leitor.nextDouble();
        double n3 = leitor.nextDouble();

        if (n1 >= n2 && n1 >= n3) {
            System.out.println("O maior é: " + n1);
        } else if (n2 >= n1 && n2 >= n3) {
            System.out.println("O maior é: " + n2);
        } else {
            System.out.println("O maior é: " + n3);
        }
        leitor.close();
    }
}
