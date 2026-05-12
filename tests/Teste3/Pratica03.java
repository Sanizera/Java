//Crie um programa que leia inteiros até que o usuário digite 0.
// o programa deve contar quantos números foram digitados, quantos eram pares, quantos eram ímpares e qual foi a soma total de todos os valores.

import java.util.Scanner;
import java.util.ArrayList;
public class Pratica03 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Integer> nums = new ArrayList<>();
        
        while(true){
            print("Digite um número inteiro != 0, ou 0 para finalizar e exibir o resultado: ");
            int num = input.nextInt();
            input.nextLine();

            if(num == 0) break;

            nums.add(num);
        }
        input.close();

        int even = 0;
        int sum = 0;
        for (int num: nums ){
            if(num % 2 == 0) even ++;
            sum += num;
        }

        int size = nums.size();
        int odd = size - even;
        println("Valores digitados = " + size);
        println("Soma de todos os valors = "+ sum);
        println("Quantidade de números pares = " + even);
        println("Quantidade de números ímpares = " + odd);
    }
    
    static void println(Object x){
        System.out.println(x);
    }

    static void print(Object x){
        System.out.print(x);
    }
}
