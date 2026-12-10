import java.util.Scanner;
public class gestorReservasCine {
    //Pondre que el numero de butacas es 20 (se puede cambiar)
    static final int MAXBUTACAS = 20; 
    public static void main(String[] args) {
        /*
            Simular la reserva de butacas de una sala de cine mediante un array.
            El programa debe mostrar las plazas disponibles,
            permitir reservar una butaca,
            cancelar una reserva y
            consultar la ocupación de la sala.
        */
        int contar = 0, disponibles = 0, eleccion = 0;
        int butacas[] = new int[MAXBUTACAS];
        plazasRandom(butacas, contar, disponibles);
        menu(eleccion);
    }
    public static void plazasRandom (int[] butacas, int contar, int disponibles) {
        //Poner cuales plazas estan disponibles y cuales no
        if (contar < MAXBUTACAS) {
            for (contar = 0; contar < MAXBUTACAS; contar++) {
                butacas[contar] = (int)(Math.random() * 2);
                if (butacas[contar] == 0) {
                    disponibles++;
                }
                System.out.println(butacas[contar]);
            }
        }
        System.out.println("Hay " + MAXBUTACAS + " butacas, las cuales " + disponibles + " de ellas estan disponibles");
    }
    public static void menu (int eleccion) {
        Scanner sc = new Scanner(System.in);
        boolean error = false, salir = false;
        while (salir = false) {
            if (error = false) {
                System.out.println("Bienvenido a la reserva de butacas, aqui puedes...");
                System.out.println("-1: Ver cuantas butacas hay.\n-2: Ver las butacas disponibles.\n-3: Reservar butaca.");
                System.out.println("-4: Cancelar reserva.\n-5: Consultar ocupación de la sala.\n-6: Salir");
            } else {
                System.out.println("Elija de nuevo la elección:");
            }
            System.out.print("Elección: ");
            eleccion = sc.nextInt();
            switch (eleccion) {
                case 1: System.out.println("Hay " + MAXBUTACAS + " butacas en total");
                    break;
                case 2:
                    break;
                case 3:
                    break;
                case 4:
                    break;
                case 5:
                    break;
                case 6:
                    salir = true;
                    break;
                default: System.out.println("Error: eleccion invalida");
                    error = true;
                    break;
            }
        }
        sc.close();
    }
}