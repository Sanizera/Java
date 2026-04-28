package Lists;

public class Lists05 {
    public static void main(String[] args) {
        int[] notas = {1, 2, 3, 4, 9721};

        int acumulador = 0;

        for(int i: notas){
            if (acumulador == 0) {
                acumulador = i;
                continue;
            }
            if (acumulador > i) {
                acumulador = i;
                continue;
            }
        }

        System.out.println(acumulador);
    }
    
}
