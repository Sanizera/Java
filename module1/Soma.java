package module1;

import java.util.Scanner;

public class Soma {
    public static void main(String[]args){
        Scanner leitor = new Scanner(System.in);

        System.out.println("digite o valor 1: ");
        double valor1 = leitor.nextDouble();
        leitor.nextLine();

        System.out.println("digite o valor 2:");
        double valor2 = leitor.nextDouble();
        leitor.nextLine();

        leitor.close();


        System.out.println("Valor 1: "+valor1);
        System.out.println("Valor 2: "+valor2);

        System.out.print("A soma dos dois valores: ");
        System.out.println(valor1 + valor2);

    }
}
