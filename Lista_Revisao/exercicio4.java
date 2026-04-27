package Lista_Revisao;
import java.util.Scanner;
public class exercicio4 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Digite a idade do nadador: ");
        int idade = leitor.nextInt();

        if (idade >= 5 && idade <= 7) {
            System.out.println("Categoria: Infantil");
        } else if (idade >= 8 && idade <= 17) {
            System.out.println("Categoria: Juvenil");
        } else if (idade >= 18) {
            System.out.println("Categoria: Sênior");
        } else {
            System.out.println("Sem categoria para esta idade.");
        }
        leitor.close();
    }
}