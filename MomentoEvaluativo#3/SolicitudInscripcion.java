import java.util.Date;

public class SolicitudInscripcion {
    private String idSolicitud;
    private Estudiante estudiante;
    private Materia materia;
    private Date fechaSolicitud;
    private String estado; // "PENDIENTE", "APROBADA", "RECHAZADA"

    // Constructor completo
    public SolicitudInscripcion(String idSolicitud, Estudiante estudiante, Materia materia) {
        this.idSolicitud = idSolicitud;
        this.estudiante = estudiante;
        this.materia = materia;
        this.fechaSolicitud = new Date(); // Captura la fecha y hora actual del sistema
        this.estado = "PENDIENTE";
    }

    // GETTERS Y SETTERS
    public String getIdSolicitud() {
        return idSolicitud;
    }

    public void setIdSolicitud(String idSolicitud) {
        this.idSolicitud = idSolicitud;
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public void setEstudiante(Estudiante estudiante) {
        this.estudiante = estudiante;
    }

    public Materia getMateria() {
        return materia;
    }

    public void setMateria(Materia materia) {
        this.materia = materia;
    }

    public Date getFechaSolicitud() {
        return fechaSolicitud;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        String estadoUpper = estado.toUpperCase();
        if (estadoUpper.equals("PENDIENTE") || estadoUpper.equals("APROBADA") || estadoUpper.equals("RECHAZADA")) {
            this.estado = estadoUpper;
        } else {
            System.out.println("Error: Estado de solicitud inválido.");
        }
    }

    /**
     * Muestra en consola el recibo detallado de la solicitud de inscripción.
     */
    public void mostrarDetalleSolicitud() {
        System.out.println("\n==================================================");
        System.out.println("📄 TICKET DE SOLICITUD DE INSCRIPCIÓN");
        System.out.println("==================================================");
        System.out.println("ID Solicitud : " + idSolicitud);
        System.out.println("Fecha        : " + fechaSolicitud);
        System.out.println("Estudiante   : " + (estudiante != null ? estudiante.getNombre() : "N/A"));
        System.out.println("Materia      : " + (materia != null ? materia.getNombre() : "N/A"));
        System.out.println("Estado Actual: [" + estado + "]");
        System.out.println("==================================================");
    }
}