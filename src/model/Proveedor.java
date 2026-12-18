package model;

public class Proveedor extends Persona {
    private String rubro;

    public Proveedor(Rut rut, String nombre, String correo, String rubro) {
        super(rut, nombre, correo);
        this.rubro = rubro;
    }

    public String getRubro() {
        return rubro;
    }

    public void setRubro(String rubro) {
        this.rubro = rubro;
    }

    @Override
    public void registrar() {
        System.out.println("Proveedor incorporado a la red: " + getNombre() + " - Rubro: " + rubro);
    }

    @Override
    public String mostrarDatos() {
        return "PROVEEDOR, " + super.toString() + " | Rubro: " + rubro;
    }

    @Override
    public String toString() {
        return mostrarDatos();
    }
}