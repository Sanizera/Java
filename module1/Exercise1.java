//Faça um programa que leia três números reais, a,b e x e retorne o valor de y
//segundo a equação y=ax+b
package module1;

import java.util.Scanner;

public class Exercise1 {
    public static void main(String[]args){
        System.out.print("Fórmula : y=ax+b");
        Scanner leitor = new Scanner(System.in);

        System.out.println("digite o valor de a: ");
        double a = leitor.nextDouble();
        leitor.nextLine();

        System.out.println("digite o valor de b: ");
        double b = leitor.nextDouble();
        leitor.nextLine();

        System.out.println("digite o valor de x: ");
        double x = leitor.nextDouble();
        leitor.nextLine();

        leitor.close();

        System.out.print("Resultado");
        System.out.println("y = " + (a*x + b));
    }
}
