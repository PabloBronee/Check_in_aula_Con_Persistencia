package edu.cerp.checkin.persistencia;

import edu.cerp.checkin.logic.SesionService;
import edu.cerp.checkin.model.Inscripcion;

import java.io.*;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Maneja la persistencia simple mediante un CSV.
 */
public class ArchivoManager {

    private static final String RUTA = "data/inscripciones.csv";

    /** Carga los datos desde archivo al iniciar el sistema */
    public static void cargarDatos(SesionService service) {
        File archivo = new File(RUTA);
        if (!archivo.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split(";", -1);
                if (partes.length != 4) continue;

                String nombre = partes[0];
                String documento = partes[1];
                String curso = partes[2];
                LocalDateTime fecha = LocalDateTime.parse(partes[3]);

                service.agregarInscripcion(new Inscripcion(nombre, documento, curso, fecha));
            }
        } catch (Exception e) {
            System.out.println("Error al cargar archivo: " + e.getMessage());
        }
    }

    /** Guarda todos los datos al finalizar el programa */
    public static void guardarDatos(SesionService service) {
        File carpeta = new File("data");
        if (!carpeta.exists()) carpeta.mkdirs();

        try (PrintWriter pw = new PrintWriter(new FileWriter(RUTA))) {
            for (Inscripcion i : service.listar()) {
                pw.println(i.getNombre() + ";" +
                        i.getDocumento() + ";" +
                        i.getCurso() + ";" +
                        i.getFechaHora());
            }
        } catch (Exception e) {
            System.out.println("Error al guardar archivo: " + e.getMessage());
        }
    }
}

