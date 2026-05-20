import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        // Inicializamos el lector de consola y el núcleo de la universidad
        Scanner sc = new Scanner(System.in);
        Universidad uni = new Universidad("Universidad Cooperativa de Colombia");

        int opcion;

        do {
            System.out.println("\n==================================================");
            System.out.println("      SISTEMA ACADÉMICO - UNIVERSIDAD            ");
            System.out.println("==================================================");
            System.out.println("1. Registrar estudiante");
            System.out.println("2. Buscar estudiante");
            System.out.println("3. Listar estudiantes");
            System.out.println("4. Crear materia");
            System.out.println("5. Mostrar materias");
            System.out.println("6. Inscribir estudiante en materia");
            System.out.println("7. Crear aula");
            System.out.println("8. Mostrar aulas");
            System.out.println("9. Reservar aula");
            System.out.println("10. Registrar nota en matriz");
            System.out.println("11. Ver reporte académico completo");
            System.out.println("12. Deshacer última acción ");
            System.out.println("13. Rehacer última acción ");
            System.out.println("14. Ver mapa del campus (Matriz del Grafo)");
            System.out.println("15. Calcular ruta más corta (Algoritmo Dijkstra)");
            System.out.println("16. Salir del sistema");
            System.out.println("==================================================");
            System.out.print("Seleccione una opción: ");
            
            opcion = sc.nextInt();
            sc.nextLine(); // Limpiar el salto de línea del buffer

            switch (opcion) {

                case 1:
                    System.out.println("\n--- REGISTRAR ESTUDIANTE ---");
                    System.out.print("ID / Cédula: ");
                    String id = sc.nextLine();
                    System.out.print("Nombre completo: ");
                    String nombre = sc.nextLine();
                    System.out.print("Correo electrónico: ");
                    String email = sc.nextLine();
                    System.out.print("Semestre actual: ");
                    int semestre = sc.nextInt();
                    sc.nextLine();

                    uni.registrarEstudiante(new Estudiante(id, nombre, email, semestre));
                    System.out.println("¡Estudiante registrado con éxito!");
                    break;

                case 2:
                    System.out.println("\n--- BUSCAR ESTUDIANTE ---");
                    System.out.print("Ingrese ID del estudiante: ");
                    String buscarId = sc.nextLine();
                    Estudiante encontrado = uni.buscarEstudiantePorId(buscarId);

                    if (encontrado != null) {
                        System.out.println("\n[Información Encontrada]");
                        encontrado.mostrarInformacion();
                    } else {
                        System.out.println("Error: Estudiante no encontrado.");
                    }
                    break;

                case 3:
                    System.out.println("\n--- LISTA GENERAL DE ESTUDIANTES ---");
                    if (uni.getIndiceEstudiantes().isEmpty()) {
                        System.out.println("No hay estudiantes registrados en el sistema.");
                    } else {
                        for (Estudiante est : uni.getIndiceEstudiantes().values()) {
                            est.mostrarInformacion();
                            System.out.println("------------------------------------");
                        }
                    }
                    break;

                case 4:
                    System.out.println("\n--- CREAR NUEVA MATERIA ---");
                    System.out.print("Código de la materia (ej. INF-01): ");
                    String codigo = sc.nextLine();
                    System.out.print("Nombre de la materia: ");
                    String nombreMateria = sc.nextLine();
                    System.out.print("Cupos máximos disponibles: ");
                    int cupos = sc.nextInt();
                    System.out.print("Créditos académicos: ");
                    int creditos = sc.nextInt();
                    sc.nextLine();

                    uni.agregarMateria(new Materia(codigo, nombreMateria, cupos, creditos));
                    System.out.println("¡Materia creada con éxito!");
                    break;

                case 5:
                    uni.mostrarMaterias();
                    break;

                case 6:
                    System.out.println("\n--- INSCRIBIR ESTUDIANTE ---");
                    System.out.print("ID del estudiante: ");
                    String idEst = sc.nextLine();
                    System.out.print("Código de la materia: ");
                    String codMat = sc.nextLine();

                    uni.inscribirEstudiante(idEst, codMat);
                    break;

                case 7:
                    System.out.println("\n--- CREAR NUEVA AULA ---");
                    System.out.print("Nombre/Número de aula (ej. Bloque_A_401): ");
                    String nombreAula = sc.nextLine();
                    System.out.print("Capacidad máxima de personas: ");
                    int capacidadAula = sc.nextInt();
                    sc.nextLine();

                    uni.registrarAula(new Aula(nombreAula, capacidadAula));
                    System.out.println("¡Aula registrada en el inventario!");
                    break;

                case 8:
                    System.out.println("\n--- LISTA DE AULAS (Ordenadas Alfabéticamente) ---");
                    uni.mostrarAulasOrdenadas();
                    break;

                case 9:
                    System.out.println("\n--- RESERVAR HORARIO DE AULA ---");
                    System.out.print("Nombre del aula a buscar: ");
                    String aulaBuscar = sc.nextLine();
                    
                    Aula aulaReservar = uni.obtenerAula(aulaBuscar);

                    if (aulaReservar != null) {
                        System.out.print("Día de la semana (0=Lunes, 1=Martes, ..., 6=Domingo): ");
                        int dia = sc.nextInt();
                        System.out.print("Hora del día (rango 0 a 23): ");
                        int hora = sc.nextInt();

                        if (aulaReservar.reservarHorario(dia, hora)) {
                            System.out.println("¡Excelente! El horario ha sido reservado con éxito.");
                        } else {
                            System.out.println("No se pudo reservar: El espacio ya está ocupado.");
                        }
                    } else {
                        System.out.println("Error: El aula especificada no existe.");
                    }
                    break;

                case 10:
                    System.out.println("\n--- REGISTRAR NOTA EN MATRIZ ---");
                    System.out.print("ID del estudiante: ");
                    String idNota = sc.nextLine();
                    Estudiante estNota = uni.buscarEstudiantePorId(idNota);

                    if (estNota != null) {
                        System.out.print("Número de semestre (1 a 10): ");
                        int sem = sc.nextInt();
                        System.out.print("Posición de la materia en el semestre (1 a 6): ");
                        int mat = sc.nextInt();
                        System.out.print("Calificación definitiva (0.0 a 5.0): ");
                        double nota = sc.nextDouble();

                        // Ajustamos a base 0 para la matriz nativa interna
                        estNota.registrarNota(sem - 1, mat - 1, nota);
                        System.out.println("¡Nota guardada en la matriz del estudiante!");
                    } else {
                        System.out.println("Error: Estudiante no encontrado.");
                    }
                    break;

                case 11:
                    System.out.println("\n--- REPORTE ACADÉMICO ---");
                    System.out.print("ID del estudiante: ");
                    String idReporte = sc.nextLine();
                    Estudiante estReporte = uni.buscarEstudiantePorId(idReporte);

                    if (estReporte != null) {
                        new ReporteAcademico(estReporte).mostrarReporteCompleto();
                    } else {
                        System.out.println("Error: Estudiante no encontrado.");
                    }
                    break;

                case 12:
                    System.out.println("\n--- EJECUTANDO DESHACER (UNDO) ---");
                    try {
                        uni.getSistemaDeshacer().deshacer();
                    } catch (Exception e) {
                        System.out.println("Aviso: " + e.getMessage());
                    }
                    break;

                case 13:
                    System.out.println("\n--- EJECUTANDO REHACER (REDO) ---");
                    try {
                        uni.getSistemaDeshacer().rehacer();
                    } catch (Exception e) {
                        System.out.println("Aviso: " + e.getMessage());
                    }
                    break;

                case 14:
                    uni.mostrarDistancias();
                    break;

                case 15:
                    System.out.println("\n--- NAVEGACIÓN CAMPUS (DIJKSTRA) ---");
                    System.out.print("Edificio de Origen (ej. Ingenieria): ");
                    String orig = sc.nextLine();
                    System.out.print("Edificio de Destino (ej. Cafeteria): ");
                    String dest = sc.nextLine();
                    
                    if (uni.getGrafoCampus() != null) {
                        uni.getGrafoCampus().calcularRutaMasCorta(orig, dest);
                    } else {
                        System.out.println("Error: El mapa del campus no ha sido inicializado.");
                    }
                    break;

                case 16:
                    System.out.println("\nCerrando el sistema académico. ¡Hasta pronto!");
                    break;

                default:
                    System.out.println("Opción inválida. Intente de nuevo.");
            }

        } while (opcion != 16);

        sc.close();
    }
}