import java.util.Scanner;

public class Quiz extends Evaluacion {
    
    private String tema;
    private String[] preguntas;
    private String[] respuestasCorrectas;
    private int cantidadPreguntas;

    // Constructor que se conecta con la superclase abstracta Evaluacion
    public Quiz(double porcentaje, String tema, int maxPreguntas) {
        // Inicializamos la nota en 0.0 por defecto antes de ser presentado
        super(0.0, porcentaje); 
        this.tema = tema;
        this.preguntas = new String[maxPreguntas];
        this.respuestasCorrectas = new String[maxPreguntas];
        this.cantidadPreguntas = 0;
    }

    // GETTERS Y SETTERS
    public String getTema() {
        return tema;
    }

    public void setTema(String tema) {
        this.tema = tema;
    }

    public int getCantidadPreguntas() {
        return cantidadPreguntas;
    }

    // MÉTODOS DE GESTIÓN

    ///Agrega una pregunta con su respectiva respuesta correcta al banco del Quiz.
     
    public void agregarPregunta(String pregunta, String respuestaCorrecta) {
        if (cantidadPreguntas < preguntas.length) {
            preguntas[cantidadPreguntas] = pregunta;
            respuestasCorrectas[cantidadPreguntas] = respuestaCorrecta;
            cantidadPreguntas++;
        } else {
            System.out.println("Error: Banco de preguntas lleno para este quiz.");
        }
    }

    /**
     * Simula la presentación del quiz de forma interactiva por consola.
     * Evalúa las respuestas en tiempo real y calcula la nota final (0.0 a 5.0).
     */
    public void presentarQuiz() {
        if (cantidadPreguntas == 0) {
            System.out.println("El quiz no tiene preguntas configuradas aún.");
            return;
        }

        Scanner sc = new Scanner(System.in);
        int aciertos = 0;

        System.out.println("\n==================================================");
        System.out.println(" PRESENTANDO QUIZ: " + tema.toUpperCase());
        System.out.println("==================================================");

        for (int i = 0; i < cantidadPreguntas; i++) {
            System.out.println("\nPregunta " + (i + 1) + ": " + preguntas[i]);
            System.out.print("Tu respuesta: ");
            String respuestaUsuario = sc.nextLine();

            if (respuestaUsuario.trim().equalsIgnoreCase(respuestasCorrectas[i].trim())) {
                System.out.println("¡Correcto! ➔ +1 punto");
                aciertos++;
            } else {
                System.out.println("Incorrecto. La respuesta era: " + respuestasCorrectas[i]);
            }
        }

        // Regla de tres para calcular la nota  (0.0 a 5.0)
        double notaCalculada = ((double) aciertos / cantidadPreguntas) * 5.0;
        this.setNota(notaCalculada); // El setter de Evaluacion valida que esté entre 0.0 y 5.0

        System.out.println("\n==================================================");
        System.out.println("🎉 ¡Quiz Finalizado!");
        System.out.println("Aciertos: " + aciertos + " / " + cantidadPreguntas);
        System.out.printf("Nota Obtenida: %.2f\n", this.getNota());
        System.out.printf("Peso Ponderado Real: %.2f\n", calcularNotaPonderada());
        System.out.println("==================================================");
    }

    
    @Override
    public double calcularNotaPonderada() {
        return this.nota * this.porcentaje;
    }
}