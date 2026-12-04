import java.util.Scanner;
public class vocales {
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
        leerVocales(contar, cadena, original);
    }
    public static void leerVocales(int contar, char[] cadena, String original) {
        int numVocales = 0;
        for (contar = 0; contar < original.length(); contar++) {
            switch (cadena[contar]) {
                case 'a':
                    numVocales++;
                    break;
                case 'e':
                    numVocales++;
                    break;
                case 'i':
                    numVocales++;
                    break;
                case 'o':
                    numVocales++;
                    break;
                case 'u':
                    numVocales++;
                    break;
            }
        }
        if (numVocales > 1) {
            System.out.println("-La cadena '" + original + "' tiene " + numVocales + " vocales");
        } else if (numVocales == 1) {
            System.out.println("-La cadena '" + original + "' tiene " + numVocales + " vocal");
        } else {
            System.out.print("-La cadena '" + original + "' no tiene vocales");
        }
    }
}