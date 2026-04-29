package Maps;

import java.util.*;
public class Maps03 {
    public static void main(String[] args) {
        Map<String, Integer> prices = new HashMap<>();

        prices.put("Kwid", 100000);
        prices.put("Civic", 200000);
        prices.put("Maseratti", 300000);

        System.out.println(prices.get("Maseratti"));

        prices.put("Maseratti", 350000 );

        System.out.println("novo preço = " + prices.get("Maseratti"));
    }
}
