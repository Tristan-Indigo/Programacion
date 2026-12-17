public class Cuenta {
    String titular;
    double cantidad;
    //Constructor por defecto
    Cuenta() {
        titular = "desconocido";
        cantidad = 0;
    }
    //Constructor con parametros
    Cuenta(String t, double c) {
        titular = t;
        cantidad = c;
    }
    //Metodo setTitular
    void setTitular(String t) {
        titular = t;
    }
    //Metodo setCantidad
    void setCantidad(double c) {
        cantidad = c;
    }
    //Metodo getTitular
    String getTitular() {
        return titular;
    }
    //Metodo getCantidad
    double getCantidad() {
        return cantidad;
    }
    //Ingresar
    void ingresar(double i) {
        cantidad += i;
    }
    //Retirar
    void retirar (double r) {
        cantidad -= r;
    }
}