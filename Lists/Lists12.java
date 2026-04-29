package Lists;

import java.util.Scanner;

public class Lists12 {
    public static void main(String[] args) {
        Scanner inputScanner = new Scanner(System.in);

        double[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13};
    
        double q = inputScanner.nextDouble();
        boolean res = false;


        for(int i = 0; i < numbers.length; i++){
            if (numbers[i] == q) {
                res = true;
                break;
            }
        };
        System.out.println(res);
        
        inputScanner.close();
    }
}
