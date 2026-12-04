package version.interfaz;

import version.modelo.AnalizadorVersion;
import version.modelo.VersionSoftware;

public class MainVersion {
    public static void main(String[] args) {
        VersionSoftware[] versiones = new VersionSoftware[5];
        versiones[0] = new VersionSoftware("1.0", "2026-01-10", true, 25);
        versiones[1] = new VersionSoftware("1.1", "2026-02-15", false, 14);
        versiones[2] = new VersionSoftware("1.2", "2026-03-20", true, 32);
        versiones[3] = new VersionSoftware("2.0", "2026-05-05", true, 48);
        versiones[4] = new VersionSoftware("2.1", "2026-06-12", false, 11);

        AnalizadorVersion analizador = new AnalizadorVersion(versiones);

        System.out.println("Estables: " + analizador.contarEstables());
        System.out.println("Total de cambios: " + analizador.sumarCambios());
        System.out.println("Promedio de cambios: " + analizador.calcularPromedioCambios());

        VersionSoftware encontrada = analizador.buscarVersion("1.2");
        if (encontrada != null) {
            System.out.println(encontrada.mostrarInformacion());
        } else {
            System.out.println("\nNo encontrada.");
        }

        VersionSoftware noEncontrada = analizador.buscarVersion("3.0");
        if (noEncontrada != null) {
            System.out.println(noEncontrada.mostrarInformacion());
        } else {
            System.out.println("\nNo encontrada.");
        }

        VersionSoftware masCambios = analizador.obtenerVersionMasCambios();
        if (masCambios != null) {
            System.out.println(masCambios.mostrarInformacion());
        }
    }
}
