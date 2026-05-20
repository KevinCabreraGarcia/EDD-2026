import java.util.Stack;

public class SistemaDeshacer {
    
    // Pilas nativas para el control de estados (LIFO - Last In, First Out)
    private Stack<Operacion> historialDeshacer;
    private Stack<Operacion> historialRehacer;
    private Universidad universidad;

    // Constructor
    public SistemaDeshacer(Universidad universidad) {
        this.universidad = universidad;
        this.historialDeshacer = new Stack<>();
        this.historialRehacer = new Stack<>();
    }

    /**
     * Registra una nueva operación en la pila de deshacer.
     * Cada vez que el usuario hace una acción nueva, la pila de rehacer se limpia.
     */
    public void registrarAccion(Operacion op) {
        if (op != null) {
            historialDeshacer.push(op);
            historialRehacer.clear(); // Regla estándar: nueva acción rompe la cadena de rehacer
        }
    }

    /**
     * Saca la última operación realizada y revierte su efecto en las estructuras.
     */
    public void deshacer() throws Exception {
        if (historialDeshacer.isEmpty()) {
            throw new Exception("No hay ninguna acción para deshacer.");
        }

        // Sacamos la última operación de la pila
        Operacion op = historialDeshacer.pop();
        
        // Evaluamos el tipo de operación para revertir su lógica exacta
        if (op.getTipo().equalsIgnoreCase("INSCRIPCION")) {
            Estudiante est = (Estudiante) op.getOrigen();
            Materia mat = (Materia) op.getDestino();
            
            // Revertir: sacarlo de la lista de inscritos de la materia
            mat.cancelarInscripcion(est);
            System.out.println("↩️ Deshecho: Se eliminó la inscripción de " + est.getNombre() + " en " + mat.getNombre());
        } 
        else if (op.getTipo().equalsIgnoreCase("COLA_ESPERA")) {
            Estudiante est = (Estudiante) op.getOrigen();
            Materia mat = (Materia) op.getDestino();
            
            
            // Revertir: sacarlo de la cola de espera de la materia
            mat.getColaEspera().remove(est);
            System.out.println("Deshecho: Se retiró a " + est.getNombre() + " de la cola de espera de " + mat.getNombre());
        }
        else if (op.getTipo().equalsIgnoreCase("ELIMINAR_ESTUDIANTE")) {

    Estudiante est = (Estudiante) op.getOrigen();

    universidad.registrarEstudiante(est);

    System.out.println("Deshecho: estudiante restaurado.");
}
else if (op.getTipo().equalsIgnoreCase("ELIMINAR_ESTUDIANTE")) {

    Estudiante est = (Estudiante) op.getOrigen();

    universidad.getIndiceEstudiantes().remove(est.getId());

    System.out.println("Rehecho: estudiante eliminado nuevamente.");
}
        // METODO 1: Enviamos la operación a la pila de rehacer para no perder el rastro
        historialRehacer.push(op);
    }

    /**
     * METODO 2: AGREGAR EL MÉTODO REHACER QUE FALTABA
     * Toma la última acción deshecha y la vuelve a aplicar al sistema.
     */
    public void rehacer() throws Exception {
        if (historialRehacer.isEmpty()) {
            throw new Exception("No hay ninguna acción para rehacer.");
        }

        // Sacamos la operación de la pila de rehacer
        Operacion op = historialRehacer.pop();

        if (op.getTipo().equalsIgnoreCase("INSCRIPCION") || op.getTipo().equalsIgnoreCase("COLA_ESPERA")) {
            Estudiante est = (Estudiante) op.getOrigen();
            Materia mat = (Materia) op.getDestino();
            
            try {
                // Volvemos a ejecutar la inscripción u operación original
                mat.inscribirEstudiante(est);
                System.out.println("🔁 Rehecho: " + op.getDescripcion());
            } catch (Exception e) {
                // Si vuelve a saltar una excepción (ej: cupo lleno), la notificamos
                System.out.println("No se pudo rehacer: " + e.getMessage());
            }
        }

        // La devolvemos a la pila de deshacer para permitir ciclos continuos de Undo/Redo
        historialDeshacer.push(op);
    }

    // Métodos para que la universidad monitoree las pilas si lo necesita
    public Stack<Operacion> getHistorialDeshacer() {
        return historialDeshacer;
    }

    public Stack<Operacion> getHistorialRehacer() {
        return historialRehacer;
    }
}