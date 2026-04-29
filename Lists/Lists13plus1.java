package Lists;

import java.util.Scanner;

public class Lists13plus1 {
    public static void main(String[] args) {
        Scanner inputScanner = new Scanner(System.in);

        double[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 13, 12};
        
        double bigger = 0;
        double res = 0;

        for(int i = 0; i < numbers.length; i++){
            
            if (numbers[i]> bigger) {
                res = bigger;
                bigger = numbers[i];
            }else if(numbers[i] > res && numbers[i]!= bigger){
                res = numbers[i];
            };
        };
        System.err.println(res);
        
        inputScanner.close();
    }
    
}
