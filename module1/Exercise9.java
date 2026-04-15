package module1;

import java.util.Scanner;

public class Exercise9 {
    public static void main(String[] args) {
        System.out.println("Calcule a área de uma esfera");
        Scanner leitor = new Scanner(System.in);
        
        System.out.println("insira o raio da esfera");
        double raio = leitor.nextDouble();

        leitor.close();

        double resultado = ((double)4/3)* 3.141 * (double)Math.pow(raio, 3) ;
        System.out.print("O volume da esfera é de "+resultado+ " unidade(s)³.");
    }
}
