import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Scanner;

public class CifradoXOR {

    // Realiza XOR byte a byte
    static byte[] xor(byte[] mensaje, byte[] clave) {

        byte[] resultado = new byte[mensaje.length];

        for (int i = 0; i < mensaje.length; i++) {
            resultado[i] = (byte) (mensaje[i] ^ clave[i]);
        }

        return resultado;
    }

    // Convierte los bytes a hexadecimal
    static String aHex(byte[] datos) {

        StringBuilder resultado = new StringBuilder();

        for (byte b : datos) {
            resultado.append(String.format("%02X ", b & 0xFF));
        }

        return resultado.toString().trim();
    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.println("======================================");
        System.out.println("       CIFRADO DE FLUJO MEDIANTE XOR");
        System.out.println("======================================");
        System.out.println();

        System.out.print("Introduce el mensaje: ");
        String mensajeTexto = teclado.nextLine();

        System.out.print("Introduce la clave: ");
        String claveTexto = teclado.nextLine();

        byte[] mensaje =
            mensajeTexto.getBytes(StandardCharsets.US_ASCII);

        byte[] clave =
            claveTexto.getBytes(StandardCharsets.US_ASCII);

        // Comprobar que tienen la misma longitud
        if (mensaje.length != clave.length) {

            System.out.println();
            System.out.println("ERROR: El mensaje y la clave");
            System.out.println("deben tener la misma longitud.");
            System.out.println();
            System.out.println("Longitud del mensaje: " + mensaje.length);
            System.out.println("Longitud de la clave: " + clave.length);

            teclado.close();
            return;
        }

        // Cifrar
        byte[] criptograma = xor(mensaje, clave);

        // Descifrar
        byte[] mensajeDescifrado = xor(criptograma, clave);

        System.out.println();
        System.out.println("======================================");
        System.out.println("              RESULTADOS");
        System.out.println("======================================");

        System.out.println();
        System.out.println("Mensaje original:");
        System.out.println(mensajeTexto);

        System.out.println("Mensaje en hexadecimal:");
        System.out.println(aHex(mensaje));

        System.out.println();
        System.out.println("Clave:");
        System.out.println(claveTexto);

        System.out.println("Clave en hexadecimal:");
        System.out.println(aHex(clave));

        System.out.println();
        System.out.println("Criptograma en hexadecimal:");
        System.out.println(aHex(criptograma));

        System.out.println();
        System.out.println("Mensaje descifrado:");
        System.out.println(
            new String(mensajeDescifrado, StandardCharsets.US_ASCII)
        );

        System.out.println();

        boolean correcto =
            Arrays.equals(mensaje, mensajeDescifrado);

        System.out.println(
            "¿El descifrado coincide con el mensaje original? "
            + correcto
        );

        teclado.close();
    }
}
