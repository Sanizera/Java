package Lists;

public class Lists03 {
    public static void main(String[] args) {
        int[] notas = {1, 2, 3, 4, 9721};

        int acumulador = 0;

        for(int i: notas){
            acumulador += i;
        }

        int resultado = acumulador/notas.length;
        System.out.println(resultado);
    }
}
