public class testContador {
    public static void main(String[] args) {
        Contador c1 = new Contador();
        Contador c2 = new Contador(10);
        System.out.println("Contador c1 = " + c1.getContador());
        System.out.println("Contador c2 = " + c2.getContador());
        //Incrementamos la cantidad del contador c1 por 50 y decrementamos la cantidad del contador c2 por 1
        c1.incrementar(50);
        c2.decrementar(1);
        System.out.println("Contador c1 = " + c1.getContador());
        System.out.println("Contador c2 = " + c2.getContador());
    }
}