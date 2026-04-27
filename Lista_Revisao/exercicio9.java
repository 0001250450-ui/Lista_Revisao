package Lista_Revisao;
import java.util.Scanner;

public class exercicio9 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Digite uma letra: ");
        char letra = leitor.next().toLowerCase().charAt(0);

        if (letra == 'a' || letra == 'e' || letra == 'i' || letra == 'o' || letra == 'u') {
            System.out.println("A letra é uma VOGAL.");
        } else if ((letra >= 'a' && letra <= 'z')) {
            System.out.println("A letra é uma CONSOANTE.");
        } else {
            System.out.println("Entrada inválida.");
        }
        leitor.close();
    }
}