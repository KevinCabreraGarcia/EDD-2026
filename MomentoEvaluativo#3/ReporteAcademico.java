public class ReporteAcademico {
    
    private Estudiante estudiante;

    // Constructor que recibe el estudiante a auditar
    public ReporteAcademico(Estudiante estudiante) {
        this.estudiante = estudiante;
    }

    /**
     * Recorre las estructuras internas del estudiante para imprimir un balance detallado.
     * Muestra tanto las notas nativas de la matriz como el estado de sus materias.
     */
    public void mostrarReporteCompleto() {
        if (estudiante == null) {
            System.out.println("Error: No se ha asignado un estudiante válido para el reporte.");
            return;
        }

        System.out.println("\n=======================================================");
        System.out.println("             REPORTE ACADÉMICO OFICIAL                 ");
        System.out.println("=======================================================");
        
        // Datos generales heredados y propios
        estudiante.mostrarInformacion(); 
        System.out.println("=======================================================");

        // 1. Mostrar la matriz nativa de calificaciones semestrales
        System.out.println("\n📊 MATRIZ HISTÓRICA DE CALIFICACIONES:");
        double[][] matrizNotas = estudiante.getNotasPorSemestre();
        
        //(Materias de la 1 a la 6)
        System.out.print(String.format("%-12s", "Semestre"));
        for (int m = 1; m <= 6; m++) {
            System.out.print(String.format("%-10s", "Mat " + m));
        }
        System.out.println();

        // Filas (Semestres del 1 al 10)
        for (int i = 0; i < 10; i++) {
            System.out.print(String.format("%-12s", "Semestre " + (i + 1)));
            for (int j = 0; j < 6; j++) {
                double nota = matrizNotas[i][j];
                if (nota == -1.0) {
                    System.out.print(String.format("%-10s", "N/A")); // No Asignada
                } else {
                    System.out.print(String.format("%-10.2f", nota));
                }
            }
            System.out.println();
        }

        System.out.println("-------------------------------------------------------");

        // 2. Mostrar materias en curso/aprobadas desde su lista ligada
        System.out.println("\n📚 HISTORIAL DE ASIGNATURAS ASOCIADAS:");
        java.util.LinkedList<String> codigosMaterias = estudiante.getHistorialMaterias();
        
        if (codigosMaterias.isEmpty()) {
            System.out.println("  [El estudiante no tiene asignaturas registradas en su historial]");
        } else {
            for (String codigo : codigosMaterias) {
                System.out.println("  ✓ Código del Curso registrado: " + codigo);
            }
        }
        System.out.println("=======================================================");
    }
}