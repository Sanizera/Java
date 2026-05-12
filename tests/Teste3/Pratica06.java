
import java.util.*;

public class Pratica06 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Map<String, Boolean> presences = new HashMap<>();

        while (true) {
            print("Digite o nome do aluno que deseja cadastrar, ou digite 'fim' para sair: ");
            String student = input.nextLine().trim();
            student = student.substring(0, 1).toUpperCase() + student.substring(1);
            print(student);
            if (student.toLowerCase().equals("fim")) {
                break;
            }
            if (presences.containsKey(student)) {
                println("aluno já cadastrado!");
                continue;
            }
            ;

            presences.put(student, false);

            println("Aluno cadastrado com sucesso!");
        }
        while (true) {

            println("Alunos da turma:");
            presences.forEach((student, presence) -> {
                println(student + " : " + situation(presence));
            });

            print("Digite o nome de um aluno para marcar sua presença, ou digite 'fim': ");
            String student = input.nextLine().trim();
            student = student.substring(0, 1).toUpperCase() + student.substring(1);
            if (student.toLowerCase().equals("fim")) {
                break;
            }
            if (!presences.containsKey(student)) {
                println("Aluno não pertence a turma!");
                continue;
            }
            ;

            presences.put(student, true);
            println("Presença de '" + student + "' marcada.");
        }
        input.close();

        println("---------------------------------------");
        println("Alunos presentes:");
        presences.forEach((student, presence) -> {
            if (presence) {
                println(student + " : " + situation(presence));
            }
        });

        println("---------------------------------------");
        println("Alunos ausentes:");
        presences.forEach((student, presence) -> {
            if (!presence) {
                println(student + " : " + situation(presence));
            }
        });
    }

    static String situation(boolean x) {
        if (x) {
            return "presente";
        } else {
            return "ausente";
        }
    }

    static void println(Object x) {
        System.out.println(x);
    }

    static void print(Object x) {
        System.out.print(x);
    }
}
