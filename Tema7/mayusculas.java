import java.util.Scanner;
public class mayusculas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("-Inserte una cadena: ");
        guardarCadena(sc.nextLine());
        sc.close();
    }
    public static void guardarCadena(String original) {
        int contar = 0;
        char cadena[] = new char[original.length()];
        while (contar < original.length()) {
            cadena[contar] = original.charAt(contar);
            contar++;
        }
        leerMayusculas(contar, cadena, original);
    }
    public static void leerMayusculas(int contar, char[] cadena, String original) {
        int numMayusculas = 0;
        for (contar = 0; contar < original.length(); contar++) {
            //Character.toLowerCase(char) convierte un caracter en minuscula
            if (cadena[contar] != Character.toLowerCase(cadena[contar])) {
                numMayusculas++;
            }
        }
        if (numMayusculas > 1) {
            System.out.println("-La cadena '" + original + "' tiene " + numMayusculas + " mayusculas");
        } else if (numMayusculas == 1) {
            System.out.println("-La cadena '" + original + "' tiene " + numMayusculas + " mayusculas");
        } else {
            System.out.print("-La cadena '" + original + "' no tiene mayusculas");
        }
    }
}