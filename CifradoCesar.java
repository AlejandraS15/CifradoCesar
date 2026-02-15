import java.util.Scanner;

public class CifradoCesar {

    public static String cifrar(String texto, int llave) {
        StringBuilder resultado = new StringBuilder();

        llave = llave % 26;

        for (int i = 0; i < texto.length(); i++) {
            char caracter = texto.charAt(i);

            // Mayuscula
            if (Character.isUpperCase(caracter)) {
                char cifrado = (char) ((caracter - 'A' + llave) % 26 + 'A');
                resultado.append(cifrado);

            // Minuscula
            } else if (Character.isLowerCase(caracter)) {
                char cifrado = (char) ((caracter - 'a' + llave) % 26 + 'a');
                resultado.append(cifrado);

            } else {
                resultado.append(caracter);
            }
        }

        return resultado.toString();
    }

    public static String descifrar(String texto, int llave) {
        return cifrar(texto, 26 - (llave % 26));
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Cifrado césar");
        System.out.println("1. Cifrar");
        System.out.println("2. Descifrar");
        System.out.print("Seleccione una opción: ");
        int opcion = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Ingrese el texto: ");
        String texto = scanner.nextLine();

        System.out.print("Ingrese la llave numérica: ");
        int llave = scanner.nextInt();

        if (opcion == 1) {
            String cifrado = cifrar(texto, llave);
            System.out.println("Texto cifrado: " + cifrado);

        } else if (opcion == 2) {
            String descifrado = descifrar(texto, llave);
            System.out.println("Texto descifrado: " + descifrado);

        } else {
            System.out.println("Opción inválida.");
        }

        scanner.close();
    }
}
