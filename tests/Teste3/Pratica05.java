import java.util.*;

public class Pratica05 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Map<String, Double> prices = new HashMap<>();

        while(true){
            print("Digite o nome do produto que deseja adicionar, ou digite 'fim' para sair: ");
            String product = input.nextLine().trim().toLowerCase();

            if (product.equals("fim")) {
                break;
            }
            if(prices.containsKey(product)) {
                println("Produto já cadastrado!");
                continue;
            };

            print("Digite o preço do produto '" + product + "' : ");
            double price = input.nextDouble();
            input.nextLine();

            prices.put(product, price);

            println("Produto adicionado com sucesso!");
        }

        print("Digite o nome de um produto para consulta de preço: ");
        String product = input.nextLine().trim().toLowerCase();
        input.close();

        if (prices.containsKey(product)) print(product+": R$"+prices.get(product));
        else print("Produto '"+product+ "' não encontrado!");

    }
    static void println(Object x){
        System.out.println(x);
    }

    static void print(Object x){
        System.out.print(x);
    }
}
