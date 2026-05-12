// Crie um programa que leia o nome de um aluno, e 3 notas. 
// Exiba o nome do aluno, sua média final e sua situação. (média >= 7 == aprovado)

import java.util.Scanner;

public class Pratica01 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        print("Digite o nome do(a) aluno(a): ");
        String name = input.nextLine().trim();

        double sum = 0;
        for(int i = 0; i < 3; i++){
            print("Digite a "+ (i+1) + "° nota de "+ name + ": ");
            double grade = input.nextDouble();
            input.nextLine();

            sum+= grade;
        }
        input.close();

        double average = sum/3;
        if (average >= 7) {
            print(name + " está aprovado(a), com a média final de " + average);
        }else{
            print(name + " está reprovado(a), com a média final de " + average);
        }
    }
    static void println(Object x){
        System.out.println(x);
    }

    static void print(Object x){
        System.out.print(x);
    }
}