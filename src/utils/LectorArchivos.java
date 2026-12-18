package utils;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import model.Cliente;
import model.GuiaTuristico;
import model.Proveedor;
import model.Registrable;
import model.Rut;
import model.RutInvalidoException;

public class LectorArchivos {

    public static List<Registrable> cargarEntidadesDesdeArchivo(String rutaArchivo) {
        List<Registrable> entidades = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            int numeroLinea = 0;

            while ((linea = br.readLine()) != null) {
                numeroLinea++;

                if (linea.trim().isEmpty()) {
                    continue;
                }

                String[] partes = linea.split(";");
                if (partes.length != 5) {
                    System.out.println("AVISO, Linea " + numeroLinea + " omitida: formato de columnas invalido.");
                    continue;
                }

                String tipo = partes[0].trim().toUpperCase();
                String rutTexto = partes[1].trim();
                String nombre = partes[2].trim();
                String correo = partes[3].trim();
                String datoExtra = partes[4].trim();

                try {
                    Rut rutValidado = new Rut(rutTexto);

                    switch (tipo) {
                        case "CLIENTE":
                            entidades.add(new Cliente(rutValidado, nombre, correo, datoExtra));
                            break;
                        case "GUIA":
                            entidades.add(new GuiaTuristico(rutValidado, nombre, correo, datoExtra));
                            break;
                        case "PROVEEDOR":
                            entidades.add(new Proveedor(rutValidado, nombre, correo, datoExtra));
                            break;
                        default:
                            System.out.println("AVISO, Linea " + numeroLinea + " omitida: tipo desconocido (" + tipo + ").");
                            break;
                    }
                } catch (RutInvalidoException e) {
                    System.out.println("ERROR RUT, Linea " + numeroLinea + " rechazada - " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println("ERROR ARCHIVO, No se pudo leer el archivo en " + rutaArchivo + ": " + e.getMessage());
        }

        return entidades;
    }
}