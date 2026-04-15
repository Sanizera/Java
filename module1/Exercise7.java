// Faça um programa que calcule a área de um
// círculo dado o seu diâmetro
package module1;
import java.util.Scanner;

public class Exercise7 {
    public static void main(String[] args) {
        
        Scanner leitor = new Scanner(System.in);
        
        System.out.println("insira o diâmetro do círculo");
        double diametro = leitor.nextDouble();
        
        leitor.close(); 

        double raio = diametro/2;
        double resultado = 3.141 * (raio * raio);
        System.out.print("A área do círculo é de "+resultado+ " unidades².");
    }
}
