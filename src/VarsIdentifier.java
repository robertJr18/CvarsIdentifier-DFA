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

    private int state = Q_ini;

    // Palabras reservadas básicas de C
    private static final Set<String> KEYWORDS = Set.of(
            "auto","break","case","char","const","continue","default","do","double",
            "else","enum","extern","float","for","goto","if","inline","int","long",
            "register","restrict","return","short","signed","sizeof","static","struct",
            "switch","typedef","union","unsigned","void","volatile","while","_Alignas",
            "_Alignof","_Atomic","_Bool","_Complex","_Generic","_Imaginary","_Noreturn",
            "_Static_assert","_Thread_local"
    );

    public void reset() { state = Q_ini; }

    /** Clasifica un carácter a la columna del alfabeto. */
    private int symClass(char ch) {
        if (Character.isLetter(ch) || ch == '_') return 0;
        if (Character.isDigit(ch)) return 1;
        return 2;
    }

    /** Consume un carácter y avanza de estado. */
    public void step(char ch) {
        state = matriz[state][symClass(ch)];
    }

    /** Corre el AFD sobre una cadena. */
    public boolean accepts(String s) {
        reset();
        if (s == null || s.isEmpty()) return false;
        for (int i = 0; i < s.length(); i++) step(s.charAt(i));
        return state == Q_valido;
    }

    /** Variable válida: identificador de C y NO keyword. */
    public boolean isCVariable(String s) {
        return accepts(s) && !KEYWORDS.contains(s);
    }
}
