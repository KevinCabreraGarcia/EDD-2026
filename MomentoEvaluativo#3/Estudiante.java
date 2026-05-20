import java.util.LinkedList;

public class Estudiante extends Persona {
    
    private int semestreActual;
    // Estructura lineal: Lista ligada para el registro histórico de códigos de materias
    private LinkedList<String> historialMaterias;
    // Estructura bidimensional: Matriz nativa para notas [10 Semestres][6 Materias por semestre]
    private double[][] notasPorSemestre;
     public double calcularPromedioAcumulado() {

    double suma = 0;
    int cantidad = 0;

    for (int i = 0; i < notasPorSemestre.length; i++) {

        for (int j = 0; j < notasPorSemestre[i].length; j++) {

            if (notasPorSemestre[i][j] != -1) {

                suma += notasPorSemestre[i][j];
                cantidad++;
            }
        }
    }

    if (cantidad == 0) {
        return 0;
    }

    return suma / cantidad;
}
    // Constructor completo
    public Estudiante(String id, String nombre, String email, int semestreActual) {
        // Invoca al constructor de la superclase abstracta Persona
        super(id, nombre, email); 
        this.semestreActual = semestreActual;
        this.historialMaterias = new LinkedList<>();
        this.notasPorSemestre = new double[10][6];
        
        // Inicializamos la matriz con -1.0 para indicar que no hay notas registradas aún
        inicializarMatrizNotas();
    }

    ///Llena la matriz con un valor centinela (-1.0) que representa "Sin nota".
     
    private void inicializarMatrizNotas() {
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 6; j++) {
                this.notasPorSemestre[i][j] = -1.0;
            }
        }
    }

    // GETTERS Y SETTERS
    public int getSemestreActual() {
        return semestreActual;
    }

    public void setSemestreActual(int semestreActual) {
        if (semestreActual >= 1 && semestreActual <= 10) {
            this.semestreActual = semestreActual;
        }
    }

    public LinkedList<String> getHistorialMaterias() {
        return historialMaterias;
    }

    public double[][] getNotasPorSemestre() {
        return notasPorSemestre;
    }

    // =========================================================================
    // MÉTODOS DE LÓGICA ACADÉMICA
    // =========================================================================

    //// MÉTODO CLAVE: Agrega el código de la asignatura a la lista ligada.
     
    public void agregarMateriaAlHistorial(String codigoMateria) {
        if (codigoMateria != null && !codigoMateria.trim().isEmpty()) {
            this.historialMaterias.add(codigoMateria);
        }
    }

    /// Registra una calificación definitiva en la matriz en base 0.
     
    public void registrarNota(int semestre, int posicionMateria, double nota) {
        if (semestre >= 0 && semestre < 10 && posicionMateria >= 0 && posicionMateria < 6) {
            if (nota >= 0.0 && nota <= 5.0) {
                this.notasPorSemestre[semestre][posicionMateria] = nota;
            } else {
                System.out.println("Error: La calificación debe estar en el rango de 0.0 a 5.0");
            }
        } else {
            System.out.println("Error: Índices fuera de rango para la matriz académica.");
        }
    }

    ///Implementación obligatoria del método abstracto heredado de Persona.
     
    @Override
    public void mostrarInformacion() {
        System.out.println("Estudiante: " + getNombre());
        System.out.println("ID / Cédula: " + getId());
        System.out.println("Correo: " + getEmail());
        System.out.println("Semestre Académico: " + semestreActual);
        System.out.println("Materias cursadas/inscritas actualmente: " + historialMaterias.size());
    }
}