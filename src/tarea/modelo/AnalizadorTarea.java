package tarea.modelo;

public class AnalizadorTarea {
    private Tarea[] tareas;

    public AnalizadorTarea(Tarea[] tareas) {
        this.tareas = tareas;
    }

    public int contarCompletadas() {
        int contador = 0;
        for (int i = 0; i < tareas.length; i++) {
            if (tareas[i] != null && tareas[i].isCompletada()) {
                contador++;
            }
        }
        return contador;
    }

    public int calcularHorasTotales() {
        int total = 0;
        for (int i = 0; i < tareas.length; i++) {
            if (tareas[i] != null) {
                total += tareas[i].getHorasEstimadas();
            }
        }
        return total;
    }

    public Tarea buscarPorCodigo(String codigo) {
        for (int i = 0; i < tareas.length; i++) {
            if (tareas[i] != null && tareas[i].getCodigo().equals(codigo)) {
                return tareas[i];
            }
        }
        return null;
    }

    public Tarea obtenerTareaMayorDuracion() {
        Tarea mayor = null;
        for (int i = 0; i < tareas.length; i++) {
            if (tareas[i] != null) {
                if (mayor == null || tareas[i].getHorasEstimadas() > mayor.getHorasEstimadas()) {
                    mayor = tareas[i];
                }
            }
        }
        return mayor;
    }

    public double calcularPorcentajeCompletadas() {
        int validas = 0;
        int completadas = 0;
        for (int i = 0; i < tareas.length; i++) {
            if (tareas[i] != null) {
                validas++;
                if (tareas[i].isCompletada()) {
                    completadas++;
                }
            }
        }
        if (validas == 0) {
            return 0;
        }
        return (double) completadas * 100 / validas;
    }
}
