import java.util.Scanner;
public class buscarNumero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int MAX = 20;
        int lista[] = new int[MAX];
        int contar = 1;
        int key = 0;
        System.out.println("-Inserte una cadena de " + MAX + " numeros enteros: ");
        while (contar <= MAX) {
            lista[contar - 1] = sc.nextInt();
            contar++;
        }
        System.out.print("-Inserte cual numero buscar: ");
        key = sc.nextInt();
        buscar(key, lista, contar, MAX);
        sc.close();
    }
    public static void buscar(int key, int[] lista, int contar, final int MAX) {
        boolean comprobar = false;
        for (contar = 0; contar < MAX; contar++) {
            if (key == lista[contar]) {
                System.out.print("-El numero " + key + " esta en la posicion " + contar + " del array (contando desde 0");
                System.out.println(" (contando desde 1 el numero " + key + " estara en la posicion " + (contar + 1) + " del array))");
                comprobar = true;
            }
        }
        if (comprobar == false) {
            System.out.println("-El numero " + key + " no esta en el array");
        }
    }
}