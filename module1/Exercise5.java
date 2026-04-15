//Faça um programa que calcule a média harmônica entre 
//dois números informados pelo usuário

package module1;

import java.util.Scanner;

public class Exercise5 {
        public static void main(String[]args){
        System.out.println("Calcular média Harmônica");
        Scanner leitor = new Scanner(System.in);

        System.out.println("digite o primeiro valor: ");
        double valor1 = leitor.nextDouble();
        leitor.nextLine();

        System.out.println("digite o segundo valor: ");
        double valor2 = leitor.nextDouble();
        leitor.nextLine();

        leitor.close();

        double resultado = 2/ ((1/valor1) + (1/valor2));

        System.out.print("a média harmônica dos 2 números é: " + resultado);
    }
    
}
