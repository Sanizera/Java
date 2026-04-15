//Faça um programa que calcule a média geométrica de três
//números fornecidos pelo usuário

package module1;

import java.util.Scanner;

public class Exercise4 {
    public static void main(String[]args){
        System.out.print("Calcular média geométrica");
        Scanner leitor = new Scanner(System.in);

        System.out.println("digite o primeiro valor: ");
        double valor1 = leitor.nextDouble();
        leitor.nextLine();

        System.out.println("digite o segundo valor: ");
        double valor2 = leitor.nextDouble();
        leitor.nextLine();

        System.out.println("digite o terceiro valor: ");
        double valor3 = leitor.nextDouble();
        leitor.nextLine();

        leitor.close();

        double resultado = Math.cbrt(valor1 * valor2 * valor3);

        System.out.print("a média geométrica dos 3 números é: " + resultado);
    }
    
}