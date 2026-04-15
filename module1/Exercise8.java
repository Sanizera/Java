// Faça um programa que calcule o volume de um 
// cilindro dado seu raio e sua altura

package module1;

import java.util.Scanner;

public class Exercise8 { 
    public static void main(String[] args) {
        System.out.println("Calcule a área de um cilindro");
        Scanner leitor = new Scanner(System.in);
        
        System.out.println("insira o raio da base");
        double raio = leitor.nextDouble();
        leitor.nextLine();

        System.out.println("insira o raio do cilindro");
        double altura = leitor.nextDouble();
        leitor.close(); 

        double resultado = 3.141 * (raio * raio) * altura;
        System.out.print("O volume do cilindro é de "+resultado+ " unidade(s)³.");
    }
}
