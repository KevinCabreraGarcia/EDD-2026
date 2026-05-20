import java.util.LinkedList;
import java.util.Stack;

public class ReporteAcademico {

    private Estudiante estudiante;

    // Pila para guardar historial de reportes vistos
    private Stack<String> historialReportes;

    // Constructor
    public ReporteAcademico(Estudiante estudiante) {
        this.estudiante = estudiante;
        this.historialReportes = new Stack<>();
    }

    /**
     * Muestra el reporte académico completo del estudiante
     */
    public void mostrarReporteCompleto() {

        if (estudiante == null) {
            System.out.println("Error: estudiante no válido.");
            return;
        }

        // Guardamos en la pila el reporte visualizado
        historialReportes.push(estudiante.getId());

        System.out.println("\n=======================================================");
        System.out.println("             REPORTE ACADÉMICO OFICIAL");
        System.out.println("=======================================================");

        estudiante.mostrarInformacion();

        System.out.println("=======================================================");

        // =========================================================
        // MATRIZ DE NOTAS
        // =========================================================
        System.out.println("\nMATRIZ HISTÓRICA DE CALIFICACIONES");

        double[][] matrizNotas = estudiante.getNotasPorSemestre();

        System.out.printf("%-12s", "Semestre");

        for (int j = 1; j <= 20; j++) {
            System.out.printf("%-8s", "M" + j);
        }

        System.out.println();

        for (int i = 0; i < 10; i++) {

            System.out.printf("%-12s", "Sem " + (i + 1));

            for (int j = 0; j < 20; j++) {

                double nota = matrizNotas[i][j];

                if (nota == -1) {
                    System.out.printf("%-8s", "N/A");
                } else {
                    System.out.printf("%-8.1f", nota);
                }
            }

            System.out.println();
        }

        // =========================================================
        // PROMEDIO POR SEMESTRE
        // =========================================================
        System.out.println("\n=======================================================");
        System.out.println("PROMEDIOS POR SEMESTRE");
        System.out.println("=======================================================");

        for (int i = 0; i < 10; i++) {

            double suma = 0;
            int contador = 0;

            for (int j = 0; j < 20; j++) {

                if (matrizNotas[i][j] != -1) {
                    suma += matrizNotas[i][j];
                    contador++;
                }
            }

            if (contador > 0) {

                double promedio = suma / contador;

                System.out.printf("Semestre %d -> Promedio: %.2f\n",
                        (i + 1), promedio);
            }
        }

        // =========================================================
        // PROMEDIO ACUMULADO
        // =========================================================
        double sumaTotal = 0;
        int totalNotas = 0;

        for (int i = 0; i < 10; i++) {

            for (int j = 0; j < 20; j++) {

                if (matrizNotas[i][j] != -1) {
                    sumaTotal += matrizNotas[i][j];
                    totalNotas++;
                }
            }
        }

        if (totalNotas > 0) {

            double promedioGeneral = sumaTotal / totalNotas;

            System.out.println("\n=======================================================");
            System.out.printf("PROMEDIO ACUMULADO: %.2f\n", promedioGeneral);
            System.out.println("=======================================================");
        }

        // =========================================================
        // REPORTE DE MATERIAS REPROBADAS
        // =========================================================
        System.out.println("\n=======================================================");
        System.out.println("MATERIAS REPROBADAS");
        System.out.println("=======================================================");

        boolean encontroPerdidas = false;
       
        for (int i = 0; i < 10; i++) {

            for (int j = 0; j < 20; j++) {

                double nota = matrizNotas[i][j];

                // Menor a 3.0 = perdida
                if (nota != -1 && nota < 3.0) {

                    System.out.println(
                            "Semestre " + (i + 1)
                            + " | Materia " + (j + 1)
                            + " | Nota: " + nota
                            + " -> REPROBADA"
                    );

                    encontroPerdidas = true;
                }
            }
        }

        if (!encontroPerdidas) {
            System.out.println("No hay materias reprobadas.");
        }

        // =========================================================
        // HISTORIAL DE MATERIAS
        // =========================================================
        System.out.println("\n=======================================================");
        System.out.println("HISTORIAL DE MATERIAS");
        System.out.println("=======================================================");

        LinkedList<String> historial =
                estudiante.getHistorialMaterias();

        if (historial.isEmpty()) {

            System.out.println("No hay materias registradas.");

        } else {

            for (String materia : historial) {
                System.out.println("• " + materia);
            }
        }

        // =========================================================
        // PILA DE REPORTES
        // =========================================================
        System.out.println("\n=======================================================");
        System.out.println("HISTORIAL DE REPORTES VISTOS");
        System.out.println("=======================================================");

        for (String reporte : historialReportes) {
            System.out.println("Reporte consultado de estudiante: " + reporte);
        }

        System.out.println("=======================================================");
    }

    /**
     * Simula volver al reporte anterior usando pila
     */
    public void volverReporteAnterior() {

        if (historialReportes.size() <= 1) {
            System.out.println("No hay reportes anteriores.");
            return;
        }

        // Elimina el actual
        historialReportes.pop();

        // Muestra el anterior
        String anterior = historialReportes.peek();

        System.out.println(
                "Volviendo al reporte anterior del estudiante: "
                + anterior
        );
    }
}