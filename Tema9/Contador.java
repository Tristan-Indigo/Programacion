public class Contador {
    int cantidad;
    //Constructor por defecto
    Contador() {
        cantidad = 0;
    }
    //Constructor con parametros
    Contador(int c) {
        cantidad = c;
    }
    //Metodo setContador
    void setContador(int c) {
        cantidad = c;
    }
    //Metodo getContador
    int getContador() {
        return cantidad;
    }
    //Incrementar el contador
    void incrementar(int i) {
        cantidad += i;
    }
    //Decrementar el contador
    void decrementar(int d) {
        cantidad -= d;
    }
}