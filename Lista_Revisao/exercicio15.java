package Lista_Revisao;
import java.util.Scanner;

public class exercicio15 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Digite o dia de nascimento: ");
        int dia = leitor.nextInt();
        System.out.print("Digite o mês de nascimento: ");
        int mes = leitor.nextInt();

        if ((mes == 3 && dia >= 21) || (mes == 4 && dia <= 19)) {
            System.out.println("O seu signo é ÁRIES.");
        } else {
            System.out.println("Você não é do signo de Áries.");
        }
        leitor.close();
    }
}