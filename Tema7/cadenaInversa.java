import java.util.Scanner;
public class cadenaInversa {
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
        invertir(contar, cadena, original);
    }
    public static void invertir(int contar, char[] cadena, String original) {
        char inverso[] = new char[original.length()];
        System.out.println("-La cadena '" + original + "' al revés es: ");
        for (contar = original.length(); contar > 0; contar--) {
            inverso[original.length() - contar] = cadena[contar - 1];
            System.out.print(inverso[original.length() - contar]);
        }
    }
}