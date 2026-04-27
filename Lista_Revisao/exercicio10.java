package Lista_Revisao;
import java.util.Scanner;

public class exercicio10 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Hora de início: ");
        int inicio = leitor.nextInt();
        System.out.print("Hora de fim: ");
        int fim = leitor.nextInt();

        int duracao;
        if (fim > inicio) {
            duracao = fim - inicio;
        } else {
            duracao = (24 - inicio) + fim;
        }

        System.out.println("A duração do jogo foi de " + duracao + " horas.");
        leitor.close();
    }
}