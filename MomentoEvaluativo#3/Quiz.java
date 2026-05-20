public class Quiz extends Evaluacion {

    private String tema;

    // Constructor
    public Quiz(double nota, double porcentaje, String tema) {

        super(nota, porcentaje);
        this.tema = tema;
    }

    // GETTERS Y SETTERS
    public String getTema() {
        return tema;
    }

    public void setTema(String tema) {
        this.tema = tema;
    }

    /**
     * Calcula la nota ponderada.
     */
    @Override
    public double calcularNotaPonderada() {

        return this.nota * this.porcentaje;
    }

    /**
     * Mostrar información del quiz.
     */
    public void mostrarInformacion() {

        System.out.println("===== QUIZ =====");
        System.out.println("Tema: " + tema);
        System.out.println("Nota: " + nota);
        System.out.println("Porcentaje: " + (porcentaje * 100) + "%");
        System.out.println("Nota ponderada: " + calcularNotaPonderada());
    }
}