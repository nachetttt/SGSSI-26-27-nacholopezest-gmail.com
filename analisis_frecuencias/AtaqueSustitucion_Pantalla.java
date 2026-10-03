import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class AtaqueSustitucion_Pantalla {

    private static String CRIPTOGRAMA =
        "RIJ AZKKZHC PIKCE XT ACKCUXJHX SZX, E NZ PEJXKE, PXGIK XFDKXNEQE RIPI RIPQEHCK ET OENRCNPI AXNAX ZJ RKCHXKCI AX CJAXDXJAXJRCE AX RTENX, E ACOXKXJRCE AXT RITEQIKERCIJCNPI OKXJHXDIDZTCNHE AX TE ACKXRRCIJ EJEKSZCNHE.\n\n" +
        "AZKKZHC OZX ZJ OERHIK AX DKCPXK IKAXJ XJ XT DEDXT AX TE RTENX IQKXKE XJ REHETZJVE XJ GZTCI AX 1936. DXKI AZKKZHC, RIPI IRZKKX RIJ TEN DXKNIJETCAEAXN XJ TE MCNHIKCE, JI REVI AXT RCXTI. DXKNIJCOCREQE TE HKEACRCIJ KXvITZRCIJEKCE AX TE RTENX IQKXKE. NZ XJIKPX DIDZTEKCAEA XJHKX TE RTENX HKEQEGEAIKE, KXOTXGEAE XJ XT XJHCXKKI PZTHCHZACJEKCI XJ QEKRXTIJE XT 22 AX JIvCXPQKX AX 1936, PZXNHKE XNE CAXJHCOCRERCIJ. NZ PZXKHX OZX NCJ AZAE ZJ UITDX IQGXHCvI ET DKIRXNI KXvITZRCIJEKCI XJ PEKRME. NCJ AZKKZHC SZXAI PEN TCQKX XT REPCJI DEKE SZX XT XNHETCJCNPI, RIJ TE RIPDTCRCAEA AXT UIQCXKJI AXT OKXJHX DIDZTEK V AX TE ACKXRRCIJ EJEKSZCNHE, HXKPCJEKE XJ PEVI AX 1937 TE HEKXE AX TCSZCAEK TE KXvITZRCIJ, AXNPIKETCLEJAI E TE RTENX IQKXKE V OERCTCHEJAI RIJ XTTI XT DINHXKCIK HKCZJOI OKEJSZCNHE.";

    // Frecuencias de letras en castellano, tomadas de la tabla del ejercicio.
    private static final String[] LETRAS_ES = {
        "E","A","O","L","S","N","D","R","U","I","T","C","P",
        "M","Y","Q","B","H","G","F","V","J","Ñ","Z","X","K","W"
    };

    private static final double[] FRECUENCIAS_ES = {
        16.78, 11.96, 8.69, 8.37, 7.88, 7.01, 6.87, 4.94,
        4.80, 4.15, 3.31, 2.92, 2.776, 2.12, 1.54, 1.53,
        0.92, 0.89, 0.73, 0.52, 0.39, 0.30, 0.29, 0.15,
        0.06, 0.00, 0.00
    };

    // clave[cifrada] = letra en claro
    private static Map<Character, Character> clave = new HashMap<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("============================================================");
        System.out.println(" ATAQUE POR ANALISIS DE FRECUENCIAS - SUSTITUCION SIMPLE");
        System.out.println("============================================================");
        System.out.println();
        System.out.println("Introduce el texto cifrado que quieres descifrar.");
        System.out.println("Puedes pegar varias lineas.");
        System.out.println("Cuando termines, escribe una linea vacia y pulsa ENTER.");
        System.out.println();

        StringBuilder entrada = new StringBuilder();

        while (scanner.hasNextLine()) {
            String linea = scanner.nextLine();

            if (linea.isEmpty()) {
                break;
            }

            if (entrada.length() > 0) {
                entrada.append("\n");
            }

            entrada.append(linea);
        }

        if (entrada.toString().trim().isEmpty()) {
            System.out.println("No se ha introducido ningun texto.");
            scanner.close();
            return;
        }

        CRIPTOGRAMA = entrada.toString().toUpperCase(Locale.ROOT);
        clave.clear();

        System.out.println();
        System.out.println("Texto cargado correctamente.");
        System.out.println("Caracteres: " + CRIPTOGRAMA.length());

        System.out.println();
        System.out.println("Frecuencias encontradas:");
        mostrarFrecuencias();

        System.out.println();
        System.out.println("Para empezar, escribe 'auto'.");
        System.out.println("Escribe 'ayuda' para ver todos los comandos.");

        while (true) {
            System.out.print("\ncripto> ");
            if (!scanner.hasNextLine()) {
                break;
            }

            String orden = scanner.nextLine().trim();

            if (orden.isEmpty()) {
                continue;
            }

            String[] partes = orden.split("\\s+");
            String comando = partes[0].toLowerCase(Locale.ROOT);

            switch (comando) {
                case "salir":
                case "exit":
                    System.out.println("Fin del programa.");
                    scanner.close();
                    return;

                case "ayuda":
                case "help":
                    mostrarAyuda();
                    break;

                case "mostrar":
                case "show":
                    System.out.println("\n" + descifrar(CRIPTOGRAMA));
                    break;

                case "clave":
                    mostrarClave();
                    break;

                case "frecuencias":
                case "freq":
                    mostrarFrecuencias();
                    break;

                case "patrones":
                    mostrarPatrones();
                    break;

                case "auto":
                    clave.clear();
                    clave.putAll(clavePorFrecuencia(CRIPTOGRAMA));
                    mostrarClave();
                    System.out.println("\n" + descifrar(CRIPTOGRAMA));
                    break;

                case "map":
                    if (partes.length != 3) {
                        System.out.println("Uso: map X e");
                    } else {
                        char cifrada = Character.toUpperCase(partes[1].charAt(0));
                        char clara = Character.toUpperCase(partes[2].charAt(0));
                        asignar(cifrada, clara);
                        System.out.println(descifrar(CRIPTOGRAMA));
                    }
                    break;

                case "unmap":
                    if (partes.length != 2) {
                        System.out.println("Uso: unmap X");
                    } else {
                        char cifrada = Character.toUpperCase(partes[1].charAt(0));
                        clave.remove(cifrada);
                        System.out.println("Asignacion eliminada para " + cifrada);
                    }
                    break;

                case "reset":
                    clave.clear();
                    System.out.println("Clave reiniciada.");
                    break;

                default:
                    System.out.println("Comando no reconocido. Escribe 'ayuda'.");
            }
        }

        scanner.close();
    }

    /*
     * Cuenta las letras del criptograma y las ordena de mayor a menor
     * frecuencia.
     */
    private static List<Frecuencia> calcularFrecuencias(String texto) {
        Map<Character, Integer> contador = new HashMap<>();
        int total = 0;

        for (char c : texto.toUpperCase().toCharArray()) {
            if (Character.isLetter(c)) {
                contador.put(c, contador.getOrDefault(c, 0) + 1);
                total++;
            }
        }

        List<Frecuencia> resultado = new ArrayList<>();

        for (Map.Entry<Character, Integer> entrada : contador.entrySet()) {
            double porcentaje = 100.0 * entrada.getValue() / total;
            resultado.add(new Frecuencia(
                entrada.getKey(),
                entrada.getValue(),
                porcentaje
            ));
        }

        resultado.sort((a, b) -> {
            int comparacion = Integer.compare(b.cantidad, a.cantidad);
            if (comparacion != 0) {
                return comparacion;
            }
            return Character.compare(a.letra, b.letra);
        });

        return resultado;
    }

    /*
     * Primera aproximación:
     * letra cifrada más frecuente -> letra española más frecuente,
     * segunda más frecuente -> segunda, etc.
     */
    private static Map<Character, Character> clavePorFrecuencia(String texto) {
        List<Frecuencia> frecuencias = calcularFrecuencias(texto);
        Map<Character, Character> resultado = new HashMap<>();

        int limite = Math.min(frecuencias.size(), LETRAS_ES.length);

        for (int i = 0; i < limite; i++) {
            resultado.put(frecuencias.get(i).letra, LETRAS_ES[i].charAt(0));
        }

        return resultado;
    }

    /*
     * Aplica la sustitución respetando mayúsculas/minúsculas,
     * espacios, signos de puntuación y números.
     */
    private static String descifrar(String texto) {
        StringBuilder resultado = new StringBuilder();

        for (char c : texto.toCharArray()) {
            char mayuscula = Character.toUpperCase(c);

            if (clave.containsKey(mayuscula)) {
                char claro = clave.get(mayuscula);

                if (Character.isLowerCase(c)) {
                    resultado.append(Character.toLowerCase(claro));
                } else {
                    resultado.append(claro);
                }
            } else {
                resultado.append(c);
            }
        }

        return resultado.toString();
    }

    /*
     * Mantiene una sustitución uno-a-uno.
     * Si una letra clara ya estaba asignada a otra cifra, se elimina
     * esa asignación anterior.
     */
    private static void asignar(char cifrada, char clara) {
        List<Character> eliminar = new ArrayList<>();

        for (Map.Entry<Character, Character> entrada : clave.entrySet()) {
            if (entrada.getValue() == clara && entrada.getKey() != cifrada) {
                eliminar.add(entrada.getKey());
            }
        }

        for (char c : eliminar) {
            clave.remove(c);
        }

        clave.put(cifrada, clara);
    }

    private static void mostrarClave() {
        if (clave.isEmpty()) {
            System.out.println("\nClave vacía.");
            return;
        }

        List<Character> letras = new ArrayList<>(clave.keySet());
        Collections.sort(letras);

        System.out.println("\nClave actual (cifra -> claro):");

        for (char c : letras) {
            System.out.print(c + "->" + clave.get(c) + "  ");
        }

        System.out.println();
    }

    private static void mostrarFrecuencias() {
        List<Frecuencia> frecuencias = calcularFrecuencias(CRIPTOGRAMA);

        System.out.println("\nFrecuencias del criptograma:");
        System.out.println("Letra\tCantidad\tPorcentaje");
        System.out.println("--------------------------------");

        for (Frecuencia f : frecuencias) {
            System.out.printf(
                "%c\t%d\t\t%.2f%%%n",
                f.letra,
                f.cantidad,
                f.porcentaje
            );
        }

        System.out.println("\nTabla de frecuencias en castellano:");

        for (int i = 0; i < LETRAS_ES.length; i++) {
            System.out.printf(
                "%s: %.3f%%%n",
                LETRAS_ES[i],
                FRECUENCIAS_ES[i]
            );
        }
    }

    private static void mostrarPatrones() {
        Pattern pattern = Pattern.compile("[A-Za-zÁÉÍÓÚÜÑáéíóúüñ]+");
        Matcher matcher = pattern.matcher(CRIPTOGRAMA);

        Map<String, Integer> palabras = new HashMap<>();

        while (matcher.find()) {
            String palabra = matcher.group().toUpperCase();
            palabras.put(
                palabra,
                palabras.getOrDefault(palabra, 0) + 1
            );
        }

        List<Map.Entry<String, Integer>> lista =
            new ArrayList<>(palabras.entrySet());

        lista.sort((a, b) -> Integer.compare(b.getValue(), a.getValue()));

        System.out.println("\nPatrones de las palabras más repetidas:");
        System.out.println("Palabra\t\tVeces\tPatrón");
        System.out.println("------------------------------------------");

        int limite = Math.min(30, lista.size());

        for (int i = 0; i < limite; i++) {
            String palabra = lista.get(i).getKey();

            System.out.printf(
                "%-15s %3d\t%s%n",
                palabra,
                lista.get(i).getValue(),
                patronPalabra(palabra)
            );
        }
    }

    /*
     * Ejemplo:
     * AZKKZHC -> 0122134
     * PEJXKE  -> 012314
     */
    private static String patronPalabra(String palabra) {
        Map<Character, Integer> ids = new HashMap<>();
        StringBuilder patron = new StringBuilder();
        int siguiente = 0;

        for (char c : palabra.toCharArray()) {
            if (!ids.containsKey(c)) {
                ids.put(c, siguiente++);
            }

            patron.append(ids.get(c));
        }

        return patron.toString();
    }

    private static void mostrarAyuda() {
        System.out.println("""

                COMANDOS

                  auto
                      Hace una nueva asignación automática por frecuencia.

                  mostrar
                      Muestra el texto descifrado con la clave actual.

                  clave
                      Muestra las sustituciones cifra -> claro.

                  frecuencias
                      Muestra las frecuencias del criptograma y la tabla española.

                  patrones
                      Muestra los patrones de las palabras repetidas.

                  map X e
                      Indica que X (cifrada) corresponde a e (clara).
                      Ejemplo: map S Q

                  unmap X
                      Elimina la sustitución de X.

                  reset
                      Borra toda la clave.

                  salir
                      Termina el programa.
                """);
    }

    private static class Frecuencia {
        char letra;
        int cantidad;
        double porcentaje;

        Frecuencia(char letra, int cantidad, double porcentaje) {
            this.letra = letra;
            this.cantidad = cantidad;
            this.porcentaje = porcentaje;
        }
    }
}
