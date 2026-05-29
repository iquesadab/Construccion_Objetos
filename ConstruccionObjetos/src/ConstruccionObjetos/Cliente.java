package ConstruccionObjetos;

import java.sql.SQLOutput;

public class Cliente {
    //Atributos
    private String nombre;
    private String apellidos;
    private String cedula;
    private char sexo;
    private String ubicacion;

    //Constructores

    public Cliente(String nombre, String apellidos, String cedula, char sexo, String ubicacion) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.cedula = cedula;
        this.sexo = sexo;
        this.ubicacion = ubicacion;
    }

    public Cliente(String nombre, String apellidos, String cedula, String ubicacion) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.cedula = cedula;
        this.ubicacion = ubicacion;
    }

    public Cliente() {
    }

    //equals
    public boolean equals(Cliente cliente){
        return cedula.equals(cliente.cedula);
    }

    //Métodos
    public void suscribirse(Suscripcion suscripcion){
        System.out.println(nombre + " " + apellidos + " adquirió una suscripción " + suscripcion.getTipo());
    }

    //toString

    @Override
    public String toString() {
        return "\nInformación del Cliente\n" +
                "Nombre: " + nombre + "\n" +
                "Apellidos: " + apellidos + "\n" +
                "Cédula: " + cedula + "\n" +
                "Sexo: " + sexo + "\n" +
                "Ubicación: " + ubicacion;
    }
}
