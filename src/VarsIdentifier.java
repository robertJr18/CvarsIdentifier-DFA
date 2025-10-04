import java.util.Set;

public class VarsIdentifier {
    // Estados
    private static final int Q_ini = 0;
    private static final int Q_valido = 1;
    private static final int Q_error  = 2;

    //Matriz de transición
    //[estado][simbolo]
    private final int[][] matriz = {
            /* INICIAL */ { Q_valido, Q_error , Q_error},
            /* VALIDO  */ { Q_valido, Q_valido, Q_error},
            /*  ERROR  */ { Q_error , Q_error , Q_error}
    };

    private int estado = Q_ini;

    // Palabras reservadas básicas de C
    private static final Set<String> KEYWORDS = Set.of(
            "auto","break","case","char","const","continue","default","do","double",
            "else","enum","extern","float","for","goto","if","inline","int","long",
            "register","restrict","return","short","signed","sizeof","static","struct",
            "switch","typedef","union","unsigned","void","volatile","while","_Alignas",
            "_Alignof","_Atomic","_Bool","_Complex","_Generic","_Imaginary","_Noreturn",
            "_Static_assert","_Thread_local"
    );

    /** Clasifica un carácter a la columna del alfabeto. */
    private int ClasificaSimbolo(char ch) {
        if (Character.isLetter(ch) || ch == '_') return 0;
        if (Character.isDigit(ch)) return 1;
        return 2;
    }

    /** Corre el AFD sobre una cadena. */
    public boolean aceptaCadena(String s) {
        estado = Q_ini;
        if (s == null || s.isEmpty()) return false;
        for (int i = 0; i < s.length(); i++) {
             estado = matriz[estado][ClasificaSimbolo(s.charAt(i))];
             if (estado == Q_error) return false;
        }
        return estado == Q_valido;
    }

    /** Variable válida: identificador de C y NO keyword. */
    public boolean EsVariableDeC(String s) {
        return aceptaCadena(s) && !KEYWORDS.contains(s);
    }
}
