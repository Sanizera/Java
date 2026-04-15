//Faça um programa que leia quatro números reais, a, b, c e x e retorne o valor de y
//segundo a equação y=ax²+bx+c
package module1;

import java.util.Scanner;

public class Exercise2 {
    public static void main(String[]args){
        System.out.print("Fórmula : y=ax²+bx+c");
        Scanner leitor = new Scanner(System.in);

        System.out.println("digite o valor de a: ");
        double a = leitor.nextDouble();
        leitor.nextLine();

        System.out.println("digite o valor de b: ");
        double b = leitor.nextDouble();
        leitor.nextLine();

        System.out.println("digite o valor de c: ");
        double c = leitor.nextDouble();
        leitor.nextLine();

        System.out.println("digite o valor de x: ");
        double x = leitor.nextDouble();
        leitor.nextLine();

        leitor.close();

        System.out.print("Resultado: ");
        System.out.println("y = " + (a*(x*x) + b*x+c));
    }
}
