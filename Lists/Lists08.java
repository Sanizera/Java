package Lists;

import java.util.Scanner;

public class Lists08 {
    public static void main(String[] args) {
        int[] numbers = new int[20];
        
        Scanner inputScanner = new Scanner(System.in);
        
        for(int i = 0; i < numbers.length; i++){
            numbers[i] = inputScanner.nextInt();
        }
        
        for(int num: numbers){
            System.out.print(num +", ");
        }

        inputScanner.close();
    }
    
}
