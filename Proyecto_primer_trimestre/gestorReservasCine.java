import java.util.Scanner;
public class gestorReservasCine {
    //Pondre que el numero de butacas es 20 (se puede cambiar) y algunas variables globales para ahorrar lineas
    static final int MAXBUTACAS = 20;
    static Scanner sc = new Scanner(System.in);
    static boolean inicializado = false;
    public static void main(String[] args) {
        int contar = 0, disponibles = 0;
        int butacas[] = new int[MAXBUTACAS];
        System.out.println("Bienvenido a la reserva de butacas");
        disponibles = plazas(butacas, contar, disponibles);
        menu(butacas, disponibles, contar);
    }
    //Inicializar y modificar la ocupacion de la sala (0 = disponible | 1 = ocupada)
    public static int plazas (int[] butacas, int contar, int disponibles) {
        for (contar = 0; contar < MAXBUTACAS; contar++) {
            //Inicializar la ocupacion de la sala si no se ha hecho anteriormente
            if (inicializado == false) {
                butacas[contar] = (int)(Math.random() * 2);
                if (butacas[contar] == 0) {
                    disponibles++;
                }
            }
            //Modificar la ocupacion de la sala
            else {
                if (butacas[contar] == 2) {
                    disponibles--;
                }
            }
        }
        inicializado = true;
        return disponibles;
    }
    //Menu de las reservas del cine
    public static void menu (int[] butacas, int disponibles, int contar) {
        int eleccionMenu = 0, eleccionReserva = 0;
        boolean salir = false, reservado = false;
        while (salir == false) {
            System.out.println("Elija una de las opciones:\n-1: Ver cuantas butacas hay.\n-2: Ver las butacas disponibles.\n-3: Reservar butaca.");
            System.out.print("-4: Cancelar reserva.\n-5: Consultar ocupación de la sala.\n-6: Salir.\n Elección: ");
            eleccionMenu = sc.nextInt();
            switch (eleccionMenu) {
                //Mostrar plazas totales
                case 1: System.out.println("| Hay " + MAXBUTACAS + " butacas en total |");
                    break;
                //Mostrar plazas disponibles
                case 2: System.out.println("| Hay " + plazas(butacas, contar, disponibles) + " butacas disponibles |");
                    break;
                //Reservar butaca
                case 3:
                    if (reservado == true && eleccionReserva != -2) {
                        System.out.println("| Ya reservaste previamente en la butaca numero " + eleccionReserva + " |");
                    } else {
                        eleccionReserva = reservar(butacas, eleccionReserva);
                        reservado = true;
                        if (eleccionReserva != -2) {
                            System.out.println("| Se reservado la butaca numero " + eleccionReserva + " |");
                        }
                    }
                    break;
                case 4:
                //Cancelar reserva
                    if (reservado == false || eleccionReserva == -2) {
                        System.out.println("| No tienes ninguna reserva previa |");
                    } else {
                        butacas[eleccionReserva - 1] = 0;
                        reservado = false;
                        System.out.println("| Se ha eliminado la reserva de la butaca numero " + eleccionReserva + " |");
                    }
                    break;
                //Consultar la ocupacion de la sala
                case 5: ocupacion(butacas, eleccionReserva);
                    break;
                case 6:
                    salir = true;
                    break;
                default: System.out.println("| Error: eleccion invalida |");
                    break;
            }
        }
    }
    //Reservar butaca (2 = reservadas por el "jugador/usuario")
    public static int reservar (int[] butacas, int eleccion) {
        boolean error = false;
        System.out.print("¿Cual butaca deseas reservar?\nElección: ");
        eleccion = sc.nextInt();
        if (eleccion < 1 || eleccion > MAXBUTACAS) {
            System.out.println("| Error: eleccion invalida |");
            return eleccion = -2;
        } else {
            //Comprobar que no este reservada
            for (int contar = 0; contar < MAXBUTACAS; contar++) {
                if (butacas[eleccion - 1] == 1) {
                    error = true;
                    break;
                }
            }
            if (error == true) {
                System.out.println("| No puedes elejir una butaca ya ocupada |");
                return eleccion = -2;
            } else {
                butacas[eleccion - 1] = 2;
                return eleccion;
            }
        }
    }
    //Consultar la ocupacion de la sala (0 = disponible | 1 = ocupada | 2 = reservadas por el "jugador/usuario")
    public static void ocupacion (int[] butacas, int eleccion) {
        for (int contar = 0; contar < MAXBUTACAS; contar++) {
            if (butacas[contar] == 0) {
                System.out.println("| Numero " + (contar + 1) +": Disponible\t\t|");
            } else if (butacas[contar] == 1) {
                System.out.println("| Numero " + (contar + 1) + ": Ocupada\t\t|");
            } else {
                System.out.println("| Numero " + (contar + 1) + ": Reservada (por ti)\t|");
            }
        }
    }
}