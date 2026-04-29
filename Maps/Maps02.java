package Maps;
/*
    Uma aplicação precisa armazenar o nome de algumas cidades e suas populações. 
    Após inserir os dados em um Map, o programa deve exibir a população de uma cidade 
    específica deinida no código
 */
import java.util.*;
public class Maps02 {
    public static void main(String[] args) {
        Map<String, Integer> populations = new HashMap<>();

        populations.put("Camboriu", 100000);
        populations.put("BalnearioCamboriu", 200000);
        populations.put("Itajai", 300000);

        System.out.println(populations.get("Itajai"));
    }
}
