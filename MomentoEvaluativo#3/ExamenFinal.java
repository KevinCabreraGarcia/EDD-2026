public class ExamenFinal extends Evaluacion {

    private boolean acumulativo;

    // Constructor
    public ExamenFinal(double nota, double porcentaje, boolean acumulativo) {

        super(nota, porcentaje);
        this.acumulativo = acumulativo;
    }

    // GETTERS Y SETTERS
    public boolean isAcumulativo() {
        return acumulativo;
    }

    public void setAcumulativo(boolean acumulativo) {
        this.acumulativo = acumulativo;
    }

    /**
     * Calcula la nota ponderada.
     */
    @Override
    public double calcularNotaPonderada() {

        return this.nota * this.porcentaje;
    }

    /**
     * Mostrar información del examen final.
     */
    public void mostrarInformacion() {

        System.out.println("===== EXAMEN FINAL =====");
        System.out.println("Acumulativo: " + acumulativo);
        System.out.println("Nota: " + nota);
        System.out.println("Porcentaje: " + (porcentaje * 100) + "%");
        System.out.println("Nota ponderada: " + calcularNotaPonderada());
    }
}