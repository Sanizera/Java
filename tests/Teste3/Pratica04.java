import java.util.Scanner;
import java.util.ArrayList;
public class Pratica04 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<String> products = new ArrayList<>();

        while(true){
            print("Digite o nome do produto que deseja adicionar, ou digite 'fim' para sair: ");
            String product = input.nextLine().trim();

            if (product.toLowerCase().equals("fim")) {
                break;
            }

            products.add(product);
            println("Produto adicionado com sucesso!");
        }
        input.close();
        
        println("Produtos cadastrados:");
        products.forEach(product -> println(product));

        print("Número de produtos cadastrados = " + products.size());

    }
    static void println(Object x){
        System.out.println(x);
    }

    static void print(Object x){
        System.out.print(x);
    }
}
