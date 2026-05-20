public abstract class Evaluacion {

    protected double nota;
    protected double porcentaje;

    // Constructor
    public Evaluacion(double nota, double porcentaje) {

        this.nota = nota;
        this.porcentaje = porcentaje;
    }

    // GETTERS Y SETTERS
    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {

        if (nota >= 0.0 && nota <= 5.0) {
            this.nota = nota;
        }
    }

    public double getPorcentaje() {
        return porcentaje;
    }

    public void setPorcentaje(double porcentaje) {

        if (porcentaje >= 0.0 && porcentaje <= 1.0) {
            this.porcentaje = porcentaje;
        }
    }

    /**
     * Método abstracto obligatorio para todas las evaluaciones.
     */
    public abstract double calcularNotaPonderada();
}