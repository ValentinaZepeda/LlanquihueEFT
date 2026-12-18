package app;

import data.GestorAgencia;
import java.util.List;
import model.Cliente;
import model.Persona;
import model.Registrable;
import model.Rut;
import model.RutInvalidoException;
import utils.LectorArchivos;


public class Main {

    public static void main(String[] args) {
        System.out.println("                                                    ");
        System.out.println("   SISTEMA DE GESTION - LLANQUIHUE TOUR (EFT S9)    ");
        System.out.println("                                                    \n");

        GestorAgencia gestor = new GestorAgencia();

        System.out.println("    1. CARGANDO DATOS DESDE ARCHIVO personas.txt    ");
        String rutaArchivo = "src/utils/personas.txt";
        List<Registrable> entidadesCargadas = LectorArchivos.cargarEntidadesDesdeArchivo(rutaArchivo);

        gestor.agregarEntidad(entidadesCargadas);

        System.out.println("\n    2. REGISTRO MANUAL Y VALIDACION DE RUT    ");
        try {
            Rut rutValido = new Rut("20111222-5");
            Cliente nuevoCliente = new Cliente(rutValido, "Sofia Vargas", "sofia.vargas@gmail.cl", "Puerto Montt");
            gestor.agregarEntidad(nuevoCliente);
        } catch (RutInvalidoException e) {
            System.out.println("[ERROR] No se pudo registrar el cliente: " + e.getMessage());
        }

        try {
            Rut rutMalo = new Rut("999-A");
            Cliente clienteFallido = new Cliente(rutMalo, "Usuario Prueba", "prueba@mail.cl", "Osorno");
            gestor.agregarEntidad(clienteFallido);
        } catch (RutInvalidoException e) {
            System.out.println("[VALIDACION OK] Excepcion capturada -> " + e.getMessage());
        }

        gestor.mostrarTodasLasEntidades();
        System.out.println("\nTotal de entidades activas en sistema: " + gestor.obtenerTotalEntidades());

        System.out.println("\n    3. BUSQUEDA DE PERSONA POR RUT    ");
        String rutBuscado = "15678901-3";
        Persona encontrada = gestor.buscarPorRut(rutBuscado);
        if (encontrada != null) {
            System.out.println("Resultado para RUT " + rutBuscado + ": " + encontrada.mostrarDatos());
        } else {
            System.out.println("No se encontro ninguna persona con el RUT " + rutBuscado);
        }

        System.out.println("\n    4. FILTRO POR CATEGORIA: GUIAS TURISTICOS    ");
        List<Registrable> soloGuias = gestor.filtrarPorTipo("GUIA");
        for (Registrable guia : soloGuias) {
            System.out.println(guia.mostrarDatos());
        }

        System.out.println("\n                                                   ");
        System.out.println("          FIN DE LA EJECUCION DEL SISTEMA           ");
        System.out.println("                                                    ");
    }
}