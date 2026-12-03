import java.util.Scanner;
public class ordenarPositivosYNegativos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int MAX;
        int contar = 1;
        System.out.print("Inserte cuantos números quieres (minimo 2): ");
        MAX = sc.nextInt();
        if (MAX > 1) {
            Double lista[] = new Double[MAX];
            System.out.println("Inserte una cadena de " + MAX + " numero: ");
            while (contar <= MAX) {
                lista[contar - 1] = sc.nextDouble();
                contar++;
            }
            ordenar(lista, contar, MAX);
        } else {
            System.out.println("Para ordenar varios números, se necesita mas de 1 número");
        }
        sc.close();
    }
    public static void ordenar(Double[] lista, int contar, final int MAX) {
        System.out.println("Los " + MAX + " números ordenados ascendentemente son: ");
        //El metodo Arrays.sort ordena ascendentemente automaticamente con solo 1 linea de codigo
        java.util.Arrays.sort(lista);
        for (contar = 0; contar < MAX; contar++) {
            if (MAX > 2 && MAX - contar > 2) {
                System.out.print(lista[contar] + ", ");
            } else if (MAX > 1 && MAX - contar > 1) {
                System.out.print(lista[contar] + " y ");
            } else {
                System.out.print(lista[contar]);
            }
        }
    }
}