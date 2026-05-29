package ConstruccionObjetos;

public class Suscripcion {
    //Atributos
    private String tipo;
    private double costo;
    private String periodicidad;

    //Constructor

    public Suscripcion(String tipo, double costo, String periodicidad) {
        this.tipo = tipo;
        this.costo = costo;
        this.periodicidad = periodicidad;
    }

    // Getters and Setters
    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getCosto() {
        return costo;
    }

    public void setCosto(double costo) {
        this.costo = costo;
    }

    public String getPeriodicidad() {
        return periodicidad;
    }

    public void setPeriodicidad(String periodicidad) {
        this.periodicidad = periodicidad;
    }

    //equals
    public boolean equals(Suscripcion suscripcion){
        return tipo.equals(suscripcion.tipo)
                && costo == suscripcion.costo
                && periodicidad.equals(suscripcion.periodicidad);
    }

    //toString
    @Override
    public String toString() {
        return "\nSuscripciones \n" +
                "Tipo de suscripción: " + tipo + "\n" +
                "Costo: " + costo + "\n" +
                "Periodicidad: " + periodicidad;
    }
}
