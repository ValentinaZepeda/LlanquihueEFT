package model;

public class GuiaTuristico extends Persona {
    private String idioma;

    public GuiaTuristico(Rut rut, String nombre, String correo, String idioma) {
        super(rut, nombre, correo);
        this.idioma = idioma;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    @Override
    public void registrar() {
        System.out.println("Guia turistico habilitado en sistema: " + getNombre() + " - Idioma: " + idioma);
    }

    @Override
    public String mostrarDatos() {
        return "GUIA TURISTICO, " + super.toString() + " | Idioma: " + idioma;
    }

    @Override
    public String toString() {
        return mostrarDatos();
    }
}