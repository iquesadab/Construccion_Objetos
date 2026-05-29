package ConstruccionObjetos;

public class Main {

    public static void main(String[] args) {
        Cliente clienteUno = new Cliente("Amanda", "Alvarez Quesada", "210770530",'F', "Grecia, Alajuela, Costa Rica");
        Cliente clienteDos = new Cliente("Ismael", "Alvarez Quesada", "210770530", "Grecia, Alajuela, Costa Rica");
        Cliente clienteTres= new Cliente();

        Suscripcion suscripcionUno = new Suscripcion("Básico", 25,"1 mes");
        Suscripcion suscripcionDos = new Suscripcion("Premium", 50,"3 meses");
        Suscripcion suscripcionTres = new Suscripcion("Familiar", 120, "12 meses");

        clienteUno.suscribirse(suscripcionUno);
        clienteDos.suscribirse(suscripcionDos);
        clienteTres.suscribirse(
                new Suscripcion("VIP", 200, "24 meses")
        );

        System.out.println(clienteDos.toString());
        System.out.println(suscripcionDos.toString());
    }
}
