public class Aula {
    private String nombre;
    private int capacidad;
    
    // Matriz de disponibilidad: true = libre, false = ocupado
    // Filas: 7 días de la semana (0 = Lunes, 6 = Domingo)
    
    private boolean[][] horarioDisponibilidad;

    // Constructor
    public Aula(String nombre, int capacidad) {
        this.nombre = nombre;
        this.capacidad = capacidad; 
        // Inicializamos la matriz para 7 días y 24 horas
        this.horarioDisponibilidad = new boolean[7][24];
        inicializarMatriz();
    }
 
    // Llena la matriz indicando que al principio todas las horas están libres 
    private void inicializarMatriz() {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 24; j++) {
                horarioDisponibilidad[i][j] = true;
            }
        }
    }

    // GETTERS Y SETTERS
    public String getNombre() {
        return nombre;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public boolean[][] getHorarioDisponibilidad() {
        return horarioDisponibilidad;
    }

    ///true si se pudo reservar con éxito, false si ya estaba ocupado o parámetros inválidos.
    
    public boolean reservarHorario(int dia, int hora) {
        // Validación de rangos para evitar un ArrayIndexOutOfBoundsException
        if (dia < 0 || dia >= 7 || hora < 0 || hora >= 24) {
            System.out.println("Error: Día (0-6) o hora (0-23) fuera de rango.");
            return false;
        }

        // Si está libre (true), lo cambiamos a ocupado (false)
        if (horarioDisponibilidad[dia][hora]) {
            horarioDisponibilidad[dia][hora] = false; 
            return true;
        }

        return false; // Ya estaba ocupado
    }
    public void liberar(int dia, int hora, int duracion) {

    for (int i = hora; i < hora + duracion; i++) {
        horarioDisponibilidad[dia][i] = false;
    }

    System.out.println("Horario liberado.");
}
    // Libera un horario previamente ocupado.
     
    public void liberarHorario(int dia, int hora) {
        if (dia >= 0 && dia < 7 && hora >= 0 && hora < 24) {
            horarioDisponibilidad[dia][hora] = true;
        }
    }
}