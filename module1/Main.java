package module1;

import java.util.Scanner;

public class Main {
    public static void main(String[]args){
        Scanner leitor = new Scanner(System.in);

        System.out.println("Digite o primeiro valor");
        double valor1 = leitor.nextDouble();
        leitor.nextLine();

        System.out.println("Digite o segundo valor");
        double valor2 = leitor.nextDouble();
        leitor.nextLine();

        leitor.close();
        
        System.out.print("Segundo valor: ");
        System.out.println(valor2);
        
        System.out.print("Primeiro valor: ");
        System.out.println(valor1);
        

    }
}
