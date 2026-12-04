package tarea.interfaz;

import tarea.modelo.AnalizadorTarea;
import tarea.modelo.Tarea;

public class MainTarea {
    public static void main(String[] args) {
        Tarea[] tareas = new Tarea[6];
        tareas[0] = new Tarea("T01", "Diseño BD", 8, true);
        tareas[1] = new Tarea("T02", "Login", 6, true);
        tareas[2] = new Tarea("T03", "CRUD Usuarios", 12, false);
        tareas[3] = new Tarea("T04", "Reportes PDF", 10, false);
        tareas[4] = new Tarea("T05", "Pruebas unitarias", 5, true);
        tareas[5] = new Tarea("T06", "Despliegue", 4, false);

        AnalizadorTarea analizador = new AnalizadorTarea(tareas);

        System.out.println("Completadas: " + analizador.contarCompletadas());
        System.out.println("Horas totales: " + analizador.calcularHorasTotales());
        System.out.println("Porcentaje completadas: " + analizador.calcularPorcentajeCompletadas() + "%");

        Tarea encontrada = analizador.buscarPorCodigo("T03");
        if (encontrada != null) {
            System.out.println(encontrada.mostrarInformacion());
        } else {
            System.out.println("\nNo encontrada.");
        }

        Tarea noEncontrada = analizador.buscarPorCodigo("T99");
        if (noEncontrada != null) {
            System.out.println(noEncontrada.mostrarInformacion());
        } else {
            System.out.println("\nNo encontrada.");
        }

        Tarea mayor = analizador.obtenerTareaMayorDuracion();
        if (mayor != null) {
            System.out.println(mayor.mostrarInformacion());
        }
    }
}
