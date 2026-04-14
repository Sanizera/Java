
package module1;

import java.util.Scanner;

public class Subtraction {
    public static void main(String[]args){
        Scanner leitor = new Scanner(System.in);

        System.out.println("digite o Primeiro valor: ");
        double valor1 = leitor.nextDouble();
        leitor.nextLine();

        System.out.println("digite o Segundo valor:");
        double valor2 = leitor.nextDouble();
        leitor.nextLine();

        leitor.close();


        System.out.println("Primeiro valor: "+valor1);
        System.out.println("Segundo valor: "+valor2);

        System.out.print("A subtração dos dois valores: ");
        System.out.println(valor1 - valor2);

    }
}
