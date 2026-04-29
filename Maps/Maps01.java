package Maps;
//Um professor deseja armazenar o nome de tres alunos e suas idades.
//use map para guardar as informações e exiba o map na tela
import java.util.Map;
import java.util.HashMap;

public class Maps01 {
    public static void main(String[] args) { 
        Map<String, Integer> idades = new HashMap<>();

        idades.put("joão", 10);
        idades.put("maria", 11);
        idades.put("mohammed", 43);

        for(String student : idades.keySet()){
            System.out.println(student + idades.get(student));
        }
    }
}
