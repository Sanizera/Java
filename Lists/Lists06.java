package Lists;

public class Lists06 {
        public static void main(String[] args) {
        int[] notas = {1, 2, 3, 4, 9721};

        int acumulador = 0;

        for(int i: notas){
            if (i % 2 == 0) {
                acumulador++;
                continue;
            }
        }

        System.out.println(acumulador);
    }
    
    
}
