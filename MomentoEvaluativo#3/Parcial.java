public class Parcial extends Evaluacion {
    
    private int numeroParcial; 

    // Constructor que invoca al de la clase padre (Evaluacion)
    public Parcial(double nota, double porcentaje, int numeroParcial) {
        super(nota, porcentaje);
        this.numeroParcial = numeroParcial;
    }

    // GETTERS Y SETTERS
    public int getNumeroParcial() {
        return numeroParcial;
    }

    public void setNumeroParcial(int numeroParcial) {
        if (numeroParcial > 0) {
            this.numeroParcial = numeroParcial;
        }
    }

    /**
     * Implementación obligatoria del método abstracto de Evaluacion.
     * Multiplica la nota obtenida en este parcial por su peso correspondiente.
     * Ejemplo: Nota 3.5 con un valor del 25% (0.25) retornará 0.875
     */
    @Override
    public double calcularNotaPonderada() {
        return this.nota * this.porcentaje;
    }
}