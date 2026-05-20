public class Profesor extends Persona {
    private String especialidad;
    private String tipoContrato; 

    // Constructor que invoca al de la clase padre 
    public Profesor(String id, String nombre, String email, String especialidad, String tipoContrato) {
        super(id, nombre, email);
        this.especialidad = especialidad;
        this.tipoContrato = tipoContrato;
    }

    // GETTERS Y SETTERS
    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public String getTipoContrato() {
        return tipoContrato;
    }

    public void setTipoContrato(String tipoContrato) {
        this.tipoContrato = tipoContrato;
    }

    /**
     * Implementación obligatoria del método abstracto de Persona.
     * Muestra en consola el perfil detallado del docente.
     */
    @Override
    public void mostrarInformacion() {
        System.out.println("=== PERFIL DOCENTE ===");
        System.out.println("ID/Código: " + getId());
        System.out.println("Nombre: " + getNombre());
        System.out.println("Email: " + getEmail());
        System.out.println("Área de Especialidad: " + especialidad);
        System.out.println("Tipo de Contratación: " + tipoContrato);
    }
}