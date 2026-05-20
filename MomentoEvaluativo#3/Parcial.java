public class Parcial extends Evaluacion {

    private int numeroParcial;

    // Constructor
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
     * Calcula la nota ponderada.
     */
    @Override
    public double calcularNotaPonderada() {

        return this.nota * this.porcentaje;
    }

    /**
     * Mostrar información del parcial.
     */
    public void mostrarInformacion() {

        System.out.println("===== PARCIAL =====");
        System.out.println("Número Parcial: " + numeroParcial);
        System.out.println("Nota: " + nota);
        System.out.println("Porcentaje: " + (porcentaje * 100) + "%");
        System.out.println("Nota ponderada: " + calcularNotaPonderada());
    }
}