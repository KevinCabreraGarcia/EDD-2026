public class ExamenFinal extends Evaluacion {
    
    // Atributo específico opcional por si requiere una descripción o campo extra
    private String observaciones;

    // Constructor que invoca al de la clase padre (Evaluacion)
    public ExamenFinal(double nota, double porcentaje) {
        super(nota, porcentaje);
        this.observaciones = "Examen Final Regular";
    }

    // Constructor sobrecargado por si quieres añadirle observaciones
    public ExamenFinal(double nota, double porcentaje, String observaciones) {
        super(nota, porcentaje);
        this.observaciones = observaciones;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    /**
     * Implementación obligatoria del método abstracto de Evaluacion.
     * Calcula el peso real de esta nota sobre la definitiva.
     * Ejemplo: Si la nota es 4.0 y el porcentaje es 0.30 (30%), retornará 1.2
     */
    @Override
    public double calcularNotaPonderada() {
        return this.nota * this.porcentaje;
    }
}