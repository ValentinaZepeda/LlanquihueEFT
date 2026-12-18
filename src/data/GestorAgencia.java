package data;

import java.util.ArrayList;
import java.util.List;
import model.Cliente;
import model.GuiaTuristico;
import model.Persona;
import model.Proveedor;
import model.Registrable;

public class GestorAgencia {
    private List<Registrable> entidades;

    public GestorAgencia() {
        this.entidades = new ArrayList<>();
    }

    public void agregarEntidad(Registrable entidad) {
        if (entidad != null) {
            entidades.add(entidad);
            entidad.registrar();
        }
    }


    public void agregarEntidad(List<Registrable> nuevasEntidades) {
        if (nuevasEntidades != null) {
            for (Registrable entidad : nuevasEntidades) {
                agregarEntidad(entidad);
            }
        }
    }

    public void mostrarTodasLasEntidades() {
        System.out.println("\n    LISTADO GENERAL DE ENTIDADES (POLIMORFISMO + INSTANCEOF)    ");
        if (entidades.isEmpty()) {
            System.out.println("No hay entidades registradas en el sistema.");
            return;
        }

        for (Registrable entidad : entidades) {
            System.out.println(entidad.mostrarDatos());

            if (entidad instanceof Cliente) {
                Cliente cliente = (Cliente) entidad;
                System.out.println("    - Accion: Enviar catalogo de tours a cliente proveniente de " + cliente.getCiudadOrigen() + ".");
            } else if (entidad instanceof GuiaTuristico) {
                GuiaTuristico guia = (GuiaTuristico) entidad;
                System.out.println("    - Accion: Disponible para asignar a rutas en idioma " + guia.getIdioma() + ".");
            } else if (entidad instanceof Proveedor) {
                Proveedor proveedor = (Proveedor) entidad;
                System.out.println("    - Accion: Coordinar convenio operativo del rubro " + proveedor.getRubro() + ".");
            }
        }
    }

    public Persona buscarPorRut(String rutBuscado) {
        if (rutBuscado == null || rutBuscado.trim().isEmpty()) {
            return null;
        }

        String rutLimpio = rutBuscado.trim();
        for (Registrable entidad : entidades) {
            if (entidad instanceof Persona) {
                Persona persona = (Persona) entidad;
                if (persona.getRut().getValor().equalsIgnoreCase(rutLimpio)) {
                    return persona;
                }
            }
        }
        return null;
    }

    public List<Registrable> filtrarPorTipo(String tipo) {
        List<Registrable> resultado = new ArrayList<>();
        if (tipo == null) {
            return resultado;
        }

        String tipoNormalizado = tipo.trim().toUpperCase();
        for (Registrable entidad : entidades) {
            if (tipoNormalizado.equals("CLIENTE") && entidad instanceof Cliente) {
                resultado.add(entidad);
            } else if (tipoNormalizado.equals("GUIA") && entidad instanceof GuiaTuristico) {
                resultado.add(entidad);
            } else if (tipoNormalizado.equals("PROVEEDOR") && entidad instanceof Proveedor) {
                resultado.add(entidad);
            }
        }
        return resultado;
    }
    
    public int obtenerTotalEntidades() {
        return entidades.size();
    }
}