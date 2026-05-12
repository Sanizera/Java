package Functions;
/*
Calcular a média final de um aluno e informar aprovado ou reprovado, considerando média 7
*/
import java.util.*;
public class Functions07 {
    public static void main(String[]args){
        Scanner input = new Scanner(System.in);

        double grade1 = input.nextDouble();
        input.nextLine();

        double grade2 = input.nextDouble();
        input.nextLine();

        input.close();

        System.out.print(situation(grade1, grade2));
    }
    static String situation(double a, double b){
        
        double med = (a + b)/2;

        if (med >= 7) {
            return "aprovado!";
        }else {
            return "reprovado!";
        }

    }

}
