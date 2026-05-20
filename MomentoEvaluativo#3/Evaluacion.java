public abstract class Evaluacion {
    protected double nota;
    protected double porcentaje; // Valor entre 0.0 y 1.0 

    // Constructor
    public Evaluacion(double nota, double porcentaje) {
        this.nota = nota;
        setPorcentaje(porcentaje);
    }

    // GETTERS Y SETTERS
    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        if (nota >= 0.0 && nota <= 5.0) {
            this.nota = nota;
        } else {
            System.out.println("Error: La nota debe estar entre 0.0 y 5.0");
        }
    }

    public double getPorcentaje() {
        return porcentaje;
    }

    public void setPorcentaje(double porcentaje) {
        // Valida si el porcentaje viene en base 100 (ej. 20.0) o en base 1 (ej. 0.20)
        if (porcentaje > 1.0 && porcentaje <= 100.0) {
            this.porcentaje = porcentaje / 100.0;
        } else if (porcentaje >= 0.0 && porcentaje <= 1.0) {
            this.porcentaje = porcentaje;
        } else {
            System.out.println("Error: Porcentaje inválido.");
        }
    }

    /// Método abstracto que calculará la nota ponderada Cada clase decidirá cómo se calcula (ej. nota * porcentaje).
     
    public abstract double calcularNotaPonderada();
}