/**
 * Excepción lanzada cuando un estudiante intenta inscribirse a una materia
 * sin haber cursado o aprobado los prerrequisitos necesarios.
 */
class PreRequisitoNoAprobadoException extends Exception {
    public PreRequisitoNoAprobadoException(String mensaje) {
        super(mensaje);
    }
}

/**
 * Excepción lanzada cuando una materia ha alcanzado el límite máximo de cupos
 * y el estudiante debe ser enviado a la cola de espera.
 */
class CupoLlenoException extends Exception {
    public CupoLlenoException(String mensaje) {
        super(mensaje);
    }
}