package Lists;

import java.util.Scanner;

public class Lists09 {
    public static void main(String[] args) {
        Scanner inputScanner = new Scanner(System.in);

        int length = inputScanner.nextInt();
        
        int[] numbers = new int[length];

        for(int i = 0; i < numbers.length; i++){
            numbers[i] = inputScanner.nextInt();
        }

        inputScanner.close();
    }
}
