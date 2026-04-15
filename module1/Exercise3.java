//Faça um programa que leia quatro números reais, 
// e retorne o valor da média aritimética 

package module1;
import java.util.Scanner;

public class Exercise3 {
    public static void main(String[]args){
        System.out.print("Calcular a média de 4 números");
        Scanner leitor = new Scanner(System.in);

        System.out.println("digite o valor 1: ");
        double valor1 = leitor.nextDouble();
        leitor.nextLine();

        System.out.println("digite o valor 2: ");
        double valor2 = leitor.nextDouble();
        leitor.nextLine();

        System.out.println("digite o valor 3: ");
        double valor3 = leitor.nextDouble();
        leitor.nextLine();

        System.out.println("digite o valor 4: ");
        double valor4 = leitor.nextDouble();
        leitor.nextLine();

        leitor.close();

        System.out.print("Resultado: ");
        System.out.println((valor1 + valor2 + valor3 + valor4)/4);
    }
}


