public class Contador {
    int numero;
    //Constructor por defecto
    Contador() {
        numero = 0;
    }
    //Constructor con parametros
    Contador(int c) {
        numero = c;
    }
    //Metodo setContador
    void setContador(int c) {
        numero = c;
    }
    //Metodo getContador
    int getContador() {
        return numero;
    }
    //Incrementar el contador
    void incrementar(int i) {
        numero += i;
    }
    //Decrementar el contador
    void decrementar(int d) {
        numero -= d;
    }
}