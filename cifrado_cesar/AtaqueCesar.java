import java.util.*;

public class AtaqueCesar {

    static final String[] PALABRAS = {
        "de", "la", "el", "en", "que", "y", "a", "los", "las",
        "un", "una", "del", "por", "con", "para", "es", "se",
        "al", "como", "su", "lo", "más", "mensaje",
        "hola", "mundo"
    };

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.println("======================================");
        System.out.println("      ATAQUE DE FUERZA BRUTA - CESAR");
        System.out.println("======================================");
        System.out.println();

        System.out.print("Introduce el mensaje cifrado: ");
        String mensaje = teclado.nextLine();

        System.out.println();
        System.out.println("Mensaje cifrado:");
        System.out.println(mensaje);
        System.out.println();

        int mejorClave = 0;
        String mejorTexto = "";
        int mejorPuntuacion = Integer.MIN_VALUE;

        for (int clave = 0; clave < 26; clave++) {

            String texto = descifrar(mensaje, clave);
            int puntuacion = puntuarEspanol(texto);

            System.out.printf(
                "Clave %2d -> %-60s Puntuacion: %d%n",
                clave, texto, puntuacion
            );

            if (puntuacion > mejorPuntuacion) {
                mejorPuntuacion = puntuacion;
                mejorClave = clave;
                mejorTexto = texto;
            }
        }

        System.out.println();
        System.out.println("======================================");
        System.out.println("           RESULTADO");
        System.out.println("======================================");
        System.out.println("Clave encontrada: " + mejorClave);
        System.out.println("Texto descifrado:");
        System.out.println(mejorTexto);
        System.out.println("Puntuacion: " + mejorPuntuacion);

        teclado.close();
    }

    static String descifrar(String texto, int clave) {

        StringBuilder resultado = new StringBuilder();

        for (char c : texto.toCharArray()) {

            if (c >= 'A' && c <= 'Z') {
                char nuevo = (char) (
                    'A' + (c - 'A' - clave + 26) % 26
                );
                resultado.append(nuevo);

            } else if (c >= 'a' && c <= 'z') {
                char nuevo = (char) (
                    'a' + (c - 'a' - clave + 26) % 26
                );
                resultado.append(nuevo);

            } else {
                resultado.append(c);
            }
        }

        return resultado.toString();
    }

    static int puntuarEspanol(String texto) {

        int puntuacion = 0;
        String minusculas = texto.toLowerCase();

        String[] palabras = minusculas.split("[^a-záéíóúüñ]+");

        for (String palabra : palabras) {
            for (String palabraComun : PALABRAS) {
                if (palabra.equals(palabraComun)) {
                    puntuacion += 10;
                }
            }
        }

        String[] grupos = {
            "que", "qui", "est", "con", "los",
            "las", "del", "ent", "ción"
        };

        for (String grupo : grupos) {
            if (minusculas.contains(grupo)) {
                puntuacion += 2;
            }
        }

        return puntuacion;
    }
}
