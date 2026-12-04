package version.modelo;

public class AnalizadorVersion {
    private VersionSoftware[] versiones;

    public AnalizadorVersion(VersionSoftware[] versiones) {
        this.versiones = versiones;
    }

    public int contarEstables() {
        int contador = 0;
        for (int i = 0; i < versiones.length; i++) {
            if (versiones[i] != null && versiones[i].isEstable()) {
                contador++;
            }
        }
        return contador;
    }

    public VersionSoftware buscarVersion(String numero) {
        for (int i = 0; i < versiones.length; i++) {
            if (versiones[i] != null && versiones[i].getNumero().equals(numero)) {
                return versiones[i];
            }
        }
        return null;
    }

    public VersionSoftware obtenerVersionMasCambios() {
        VersionSoftware mayor = null;
        for (int i = 0; i < versiones.length; i++) {
            if (versiones[i] != null) {
                if (mayor == null || versiones[i].getCantidadCambios() > mayor.getCantidadCambios()) {
                    mayor = versiones[i];
                }
            }
        }
        return mayor;
    }

    public int sumarCambios() {
        int suma = 0;
        for (int i = 0; i < versiones.length; i++) {
            if (versiones[i] != null) {
                suma += versiones[i].getCantidadCambios();
            }
        }
        return suma;
    }

    public double calcularPromedioCambios() {
        int suma = 0;
        int validas = 0;
        for (int i = 0; i < versiones.length; i++) {
            if (versiones[i] != null) {
                suma += versiones[i].getCantidadCambios();
                validas++;
            }
        }
        if (validas == 0) {
            return 0;
        }
        return (double) suma / validas;
    }
}
