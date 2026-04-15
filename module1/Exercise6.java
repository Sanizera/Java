//Faça um programa que calcule a área
//de um círculo dado o seu raio

package module1;
import java.util.Scanner;

public class Exercise6 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        
        System.out.println("insira o raio do círculo");
        double raio = leitor.nextDouble();
        
        leitor.close();

        double resultado = 3.141 * (raio * raio);
        System.out.print("A área do círculo é de "+resultado+ " unidades².");
    }
}
