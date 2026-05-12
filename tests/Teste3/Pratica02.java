//Criar programa que leia uma quantidade inteira N e, em seguida, leia N números inteiros.
//Ao final, exibir a média, a soma dos valores, o maior e o menor número informado.

import java.util.Scanner;
import java.util.ArrayList;
public class Pratica02 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        ArrayList<Integer> nums = new ArrayList<>();

        print("Digite quantos números inteiros deseja informar: ");
        int n = input.nextInt();
        input.nextLine();

        for(int i = 0; i< n; i++){
            print("Digite o "+ (i+1)+ "° número inteiro: ");
            int num = input.nextInt();
            input.nextLine(); 

            nums.add(i , num);
        }

        input.close();

        int sum = 0;
        int average = 0;
        int biggest = 0;
        int smallest = 0;
        for(int num : nums) {
            if(smallest == 0 || smallest > num){
                smallest = num;
            }
            else if(biggest < num){
                biggest = num;
            }
            sum+= num;
        }
        average = sum / n;
        
        println("Soma dos valores = "+ sum);
        println("Média dos valores = " + average);
        println("Maior valor informado = " + biggest);
        println("Menor valor informado = " + smallest);
    }
    static void println(Object x){
        System.out.println(x);
    }

    static void print(Object x){
        System.out.print(x);
    }
}
