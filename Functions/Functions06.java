package Functions;
/*
Criar uma função que receba um número inteiro positivo e retorne seu fatorial.
a main deve exibir o resultado
*/
import java.util.*;

public class Functions06 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int num = input.nextInt();
        input.nextLine();

        int result = fat(num);
        System.out.println(result);
        input.close();
    }
    static int fat (int value){
        int sum = 1;
        for(int i = value; i != 0; i--){
            sum = sum * i;
        }
        return sum;
    }
}
