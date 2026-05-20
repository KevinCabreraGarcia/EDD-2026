import java.util.HashMap;
import java.util.TreeMap;
import java.util.ArrayList;

public class Universidad {
    private String nombre;
    
    // ESTRUCTURAS DE DATOS PRINCIPALES
    private HashMap<String, Estudiante> indiceEstudiantes; // Búsqueda O(1) por ID/Cédula
    private ArrayList<Materia> catalogoMaterias;          // Lista dinámica de asignaturas
    private TreeMap<String, Aula> inventarioAulas;         // Aulas ordenadas alfabéticamente
    
    // MÓDULOS DE SOPORTE COMPLEMENTARIOS
    private SistemaDeshacer sistemaDeshacer;
    private GrafoCampus grafoCampus;

    // Constructor
    public Universidad(String nombre) {
        this.nombre = nombre;
        this.indiceEstudiantes = new HashMap<>();
        this.catalogoMaterias = new ArrayList<>();
        this.inventarioAulas = new TreeMap<>();
        
        // Inicializamos los subsistemas integrados
        this.sistemaDeshacer = new SistemaDeshacer(this);
        this.grafoCampus = new GrafoCampus(20); // Capacidad máxima para 20 edificios
        
        // Precargar mapa base del campus para simulación inmediata de Dijkstra
        inicializarMapaPredeterminado();
    }

    // GETTERS Y SETTERS
    public String getNombre() {
        return nombre;
    }

    public HashMap<String, Estudiante> getIndiceEstudiantes() {
        return indiceEstudiantes;
    }

    public ArrayList<Materia> getCatalogoMaterias() {
        return catalogoMaterias;
    }

    public TreeMap<String, Aula> getInventarioAulas() {
        return inventarioAulas;
    }

    public SistemaDeshacer getSistemaDeshacer() {
        return sistemaDeshacer;
    }

    public GrafoCampus getGrafoCampus() {
        return grafoCampus;
    }

    // =========================================================================
    // 1. GESTIÓN DE ESTUDIANTES (Manejo de HashMap)
    // =========================================================================
    public void registrarEstudiante(Estudiante est) {
        if (est != null && !indiceEstudiantes.containsKey(est.getId())) {
            indiceEstudiantes.put(est.getId(), est);
        }
    }

    public Estudiante buscarEstudiantePorId(String id) {
        return indiceEstudiantes.get(id); // Retorna null si no existe
    }

    // =========================================================================
    // 2. GESTIÓN DE MATERIAS (Manejo de ArrayList)
    // =========================================================================
    public void agregarMateria(Materia mat) {
        if (mat != null && buscarMateriaPorCodigo(mat.getCodigo()) == null) {
            catalogoMaterias.add(mat);
        }
    }

    public Materia buscarMateriaPorCodigo(String codigo) {
        for (Materia mat : catalogoMaterias) {
            if (mat.getCodigo().equalsIgnoreCase(codigo)) {
                return mat;
            }
        }
        return null;
    }

    public void mostrarMaterias() {
        System.out.println("\n--- CATÁLOGO DE MATERIAS DISPONIBLES ---");
        if (catalogoMaterias.isEmpty()) {
            System.out.println("No hay materias creadas en el sistema.");
            return;
        }
        for (Materia mat : catalogoMaterias) {
            System.out.println("• [" + mat.getCodigo() + "] " + mat.getNombre() + 
                               " | Créditos: " + mat.getCreditos() + 
                               " | Cupos: " + mat.getCuposDisponibles());
        }
    }

    /**
     * Interconecta la inscripción con el control de excepciones personalizadas 
     * y el sistema de historial (Pilas Undo/Redo).
     */
    public void inscribirEstudiante(String idEstudiante, String codigoMateria) {
        Estudiante est = buscarEstudiantePorId(idEstudiante);
        Materia mat = buscarMateriaPorCodigo(codigoMateria);

        if (est == null) {
            System.out.println("Error: El estudiante especificado no existe.");
            return;
        }
        if (mat == null) {
            System.out.println("Error: La materia especificada no existe.");
            return;
        }

        try {
            // Intentar inscribir usando la lógica interna de Materia
            mat.inscribirEstudiante(est);
            
            // Si funciona, agregamos la materia a la lista ligada del historial del alumno
            est.agregarMateriaAlHistorial(mat.getCodigo());
            
            // Registramos la operación exitosa en la pila para permitir "Deshacer"
            Operacion op = new Operacion("INSCRIPCION", est, mat, 
                "Inscripción de " + est.getNombre() + " en la materia " + mat.getNombre());
            sistemaDeshacer.registrarAccion(op);
            
            System.out.println("✨ ¡Inscripción procesada con éxito para " + est.getNombre() + "!");

        } catch (CupoLlenoException e) {
            System.out.println("⚠️ " + e.getMessage());
            
            // Guardamos el estado de cola de espera en la pila por si se desea deshacer
            Operacion op = new Operacion("COLA_ESPERA", est, mat, 
                "Ingreso a cola de espera de " + est.getNombre() + " en " + mat.getNombre());
            sistemaDeshacer.registrarAccion(op);

        } catch (PreRequisitoNoAprobadoException e) {
            System.out.println(" Error de Matrícula: " + e.getMessage());
        }
    }

    // =========================================================================
    // 3. GESTIÓN DE AULAS (Manejo de TreeMap)
    // =========================================================================
    public void registrarAula(Aula aula) {
        if (aula != null && !inventarioAulas.containsKey(aula.getNombre())) {
            inventarioAulas.put(aula.getNombre(), aula);
        }
    }

    public Aula obtenerAula(String nombre) {
        return inventarioAulas.get(nombre);
    }

    public void mostrarAulasOrdenadas() {
        if (inventarioAulas.isEmpty()) {
            System.out.println("No hay aulas registradas en el inventario.");
            return;
        }
        // Al ser un TreeMap, el recorrido por valores sale ordenado alfabéticamente de forma automática
        for (Aula aula : inventarioAulas.values()) {
            System.out.println("🏢 " + aula.getNombre() + " | Capacidad Máxima: " + aula.getCapacidad() + " personas.");
        }
    }
public void eliminarEstudiante(String id) {
    Estudiante est = indiceEstudiantes.remove(id);

    if (est != null) {

        Operacion op = new Operacion(
            "ELIMINAR_ESTUDIANTE",
            est,
            null,
            "Eliminación del estudiante " + est.getNombre()
        );

        sistemaDeshacer.registrarAccion(op);

        System.out.println("🗑️ Estudiante eliminado correctamente.");
    } else {
        System.out.println("No existe estudiante con ese ID.");
    }
}
    // =========================================================================
    // 4. MAPA DEL CAMPUS (Manejo del Grafo)
    // =========================================================================
    private void inicializarMapaPredeterminado() {
        // Configuramos conexiones base para pruebas de rutas cortas inmediatas
        grafoCampus.agregarCamino("Ingenieria", "Biblioteca", 150);
        grafoCampus.agregarCamino("Ingenieria", "Bloque_C", 300);
        grafoCampus.agregarCamino("Biblioteca", "Cafeteria", 80);
        grafoCampus.agregarCamino("Bloque_C", "Cafeteria", 120);
        grafoCampus.agregarCamino("Cafeteria", "Auditorio", 200);
    }

    public void mostrarDistancias() {
        grafoCampus.mostrarMatrizAdyacencia();
    }
}
