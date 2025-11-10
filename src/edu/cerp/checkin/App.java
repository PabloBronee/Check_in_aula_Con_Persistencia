package edu.cerp.checkin;

import edu.cerp.checkin.console.MainConsole;
import edu.cerp.checkin.logic.SesionService;
import edu.cerp.checkin.ui.CheckInGUI;
import edu.cerp.checkin.persistencia.ArchivoManager;

public class App {
    public static void main(String[] args) {

        // Por defecto: modo GUI
        boolean usarGui = true;

        // Si se pasa --gui → modo GUI
        for (String a : args) {
            if ("--gui".equalsIgnoreCase(a)) {
                usarGui = true;
            }
        }

        // Creamos el servicio
        SesionService service = new SesionService();

        // Cargar datos guardados previamente
        ArchivoManager.cargarDatos(service);

        // Si no existen datos, podés volver a cargar demo (opcional):
        // service.cargarDatosDemo();

        // Ejecutar GUI o Consola
        if (usarGui) {
            CheckInGUI.show(service);
        } else {
            MainConsole.run(service);
        }

        // Guardar datos al finalizar el programa
        // (Si la ejecución termina correctamente)
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            ArchivoManager.guardarDatos(service);
        }));
    }
}

