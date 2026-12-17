public class Cuenta {
    String titular;
    double cantidad;
    Cuenta() {
        cantidad = 1;
    }
    Cuenta (double newCantidad) {
        cantidad = newCantidad;
    }
    String getTitular() {
        return titular;
    }
    double getCantidad() {
        return cantidad;
    }
    void setCantidad(double newCantidad) {
        cantidad = newCantidad;
    }
}