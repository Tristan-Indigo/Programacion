public class testCuenta {
    public static void main(String[] args) {
        Cuenta c1 = new Cuenta();
        Cuenta c2 = new Cuenta("Pepe", 100);
        System.out.println("El titular de la cuenta c1 es " + c1.getTitular() + ", su saldo es = " + c1.getCantidad());
        System.out.println("El titular de la cuenta c2 es " + c2.getTitular() + ", su saldo es = " + c2.getCantidad());
        //Cambiamos el titular de c1 e ingresamos 200 euros
        c1.setTitular("Juan");
        c1.ingresar(200);
        System.out.println("El titular de la cuenta c1 es " + c1.getTitular() + ", su saldo es = " + c1.getCantidad());
        //Cambiamos retiramos 30 euros de c2
        c2.retirar(30);
        System.out.println("El titular de la cuenta c2 es " + c2.getTitular() + ", su saldo es = " + c2.getCantidad());
    }
}