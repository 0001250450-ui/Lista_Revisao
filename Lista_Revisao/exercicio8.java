package Lista_Revisao;
import java.util.Scanner;

public class exercicio8{
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Digite seu peso (kg): ");
        double peso = leitor.nextDouble();
        System.out.print("Digite sua altura (m): ");
        double altura = leitor.nextDouble();

        double imc = peso / (altura * altura);
        System.out.printf("Seu IMC é: %.2f%n", imc);

        if (imc < 18.5) {
            System.out.println("Abaixo do peso.");
        } else if (imc <= 24.9) {
            System.out.println("Peso ideal.");
        } else {
            System.out.println("Acima do peso.");
        }
        leitor.close();
    }
}

