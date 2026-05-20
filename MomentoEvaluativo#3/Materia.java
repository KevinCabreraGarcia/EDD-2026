import java.util.LinkedList;
import java.util.Queue;
import java.util.ArrayDeque;

public class Materia {

    private String codigo;
    private String nombre;
    private int cuposMaximos;
    private int cuposDisponibles;
    private int creditos;

    private LinkedList<String> prerequisitos;
    private LinkedList<Estudiante> inscritos;
    private Queue<Estudiante> colaEspera;

    // Constructor
    public Materia(String codigo, String nombre, int cuposMaximos, int creditos) {
        this.codigo = codigo;
        this.nombre = nombre;

        this.cuposMaximos = cuposMaximos;
        this.cuposDisponibles = cuposMaximos;

        this.creditos = creditos;

        this.prerequisitos = new LinkedList<>();
        this.inscritos = new LinkedList<>();
        this.colaEspera = new ArrayDeque<>();
    }

    // GETTERS
    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCreditos() {
        return creditos;
    }

    public int getCuposDisponibles() {
        return cuposDisponibles;
    }

    public LinkedList<String> getPrerequisitos() {
        return prerequisitos;
    }

    public LinkedList<Estudiante> getInscritos() {
        return inscritos;
    }

    public Queue<Estudiante> getColaEspera() {
        return colaEspera;
    }

    public void agregarPrerequisito(String codigoMateria) {
        prerequisitos.add(codigoMateria);
    }

    // INSCRIPCIÓN
    public void inscribirEstudiante(Estudiante e)
            throws CupoLlenoException, PreRequisitoNoAprobadoException {

        // Validar prerrequisitos usando el historial del estudiante
        for (String pre : prerequisitos) {
            if (!e.getHistorialMaterias().contains(pre)) {
                throw new PreRequisitoNoAprobadoException(
                        "Falta prerrequisito: " + pre
                );
            }
        }

        // Si no hay cupo  cola de espera (Usa la estructura Queue)
        if (cuposDisponibles <= 0) {
            colaEspera.add(e);
            throw new CupoLlenoException(
                    "Materia llena. Estudiante en cola de espera."
            );
        }

        // Inscripción normal
        inscritos.add(e);
        cuposDisponibles--;
    }
     public void cancelarInscripcion(Estudiante est) {

    inscritos.remove(est);

    cuposDisponibles++;

    System.out.println("Inscripción cancelada.");

    if (!colaEspera.isEmpty()) {

        Estudiante siguiente = colaEspera.poll();

        try {
            inscribirEstudiante(siguiente);

            System.out.println(
                " Cupo asignado automáticamente a "
                + siguiente.getNombre()
            );

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
    // CANCELAR INSCRIPCIÓN
    public void cancelarInscripcion(Estudiante e) {

        if (inscritos.remove(e)) {
            cuposDisponibles++;

            // Si hay alguien en la cola de espera, entra automáticamente
            if (!colaEspera.isEmpty()) {
                Estudiante siguiente = colaEspera.poll();
                inscritos.add(siguiente);
                cuposDisponibles--;
            }
        }
    }
}