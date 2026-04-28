package Lists;

public class Lists02 {
    public static void main(String[] args) {
        int[] notas = {1, 2, 3, 4, 9721};
        
        int acumulador = 0;

        for(int i:notas){   
            acumulador += i;
        }

        System.out.println(acumulador);
    }
}
