import java.util.ArrayList;

public class Facultad {
    private String nombre;
    private String decano;
    
    // Lista dinámica  para agrupar las materias de esta facultad
    private ArrayList<Materia> materiasAsociadas;

    // Constructor
    public Facultad(String nombre, String decano) {
        this.nombre = nombre;
        this.decano = decano;
        this.materiasAsociadas = new ArrayList<>();
    }

    // GETTERS Y SETTERS
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDecano() {
        return decano;
    }

    public void setDecano(String decano) {
        this.decano = decano;
    }

    public ArrayList<Materia> getMateriasAsociadas() {
        return materiasAsociadas;
    }

    // MÉTODOS DE GESTIÓN

    /// Añade una materia al plan de estudios de esta facultad.
     
    public void asociarMateria(Materia mat) {
        if (mat != null && !materiasAsociadas.contains(mat)) {
            materiasAsociadas.add(mat);
        }
    }

    /// Muestra en consola la información básica de la facultad y sus materias asignadas.
     
    public void mostrarInformacionFacultad() {
        System.out.println("--- FACULTAD DE " + nombre.toUpperCase() + " ---");
        System.out.println("Decano: " + decano);
        System.out.println("Materias ofertadas:");
        if (materiasAsociadas.isEmpty()) {
            System.out.println("  [No hay materias registradas en esta facultad]");
        } else {
            for (Materia m : materiasAsociadas) {
                System.out.println("  - " + m.getNombre() + " (Código: " + m.getCodigo() + ")");
            }
        }
    }
}