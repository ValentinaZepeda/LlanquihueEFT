package model;

public class Cliente extends Persona {
    private String ciudadOrigen;

    public Cliente(Rut rut, String nombre, String correo, String ciudadOrigen) {
        super(rut, nombre, correo);
        this.ciudadOrigen = ciudadOrigen;
    }

    public String getCiudadOrigen() {
        return ciudadOrigen;
    }

    public void setCiudadOrigen(String ciudadOrigen) {
        this.ciudadOrigen = ciudadOrigen;
    }

    @Override
    public void registrar() {
        System.out.println("Cliente registrado correctamente: " + getNombre() + " (" + getRut() + ")");
    }

    @Override
    public String mostrarDatos() {
        return "CLIENTE, " + super.toString() + " | Origen: " + ciudadOrigen;
    }

    @Override
    public String toString() {
        return mostrarDatos();
    }
}