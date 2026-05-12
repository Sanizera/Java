/*
utilizar um set para armazenar nomes de participantes de um evento e para cada nome o sistema deve verificar se a pessoa já entrou anteriormente. 
caso seja a primeira vez, o nome deve ser registrado e a entrada perimitida.
caso o nome já exista, o sistema deve informar que a entrada já doi registrada anteriormente 
*/  
package Lists;

import java.util.*;

public class Set01 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("digite 'exit' para encerrar");

        Set<String> names = new HashSet<>();

        while (true) {
            String x = input.nextLine();

            if (x.equals("exit")) {
                break;
            }
            if (!names.contains(x)){
                names.add(x); 
                System.out.println("Entrada realizada com sucesso.");
            } else {
                System.out.println("Entrada já registrada anteriormente");
            }
        }
        input.close();
        System.out.println(names);
    }
}