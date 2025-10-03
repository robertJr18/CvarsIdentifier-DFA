import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        VarsIdentifier dfa = new VarsIdentifier();
        Scanner sc = new Scanner(System.in);
        System.out.println("Escribe candidatos a variable C (ENTER para salir):");
        while (true) {
            System.out.print("> ");
            String s = sc.nextLine();
            if (s.isEmpty()) break;
            System.out.println(dfa.EsVariableDeC(s) ? "VALIDA" : "INVALIDA");
        }
        sc.close();
    }
}